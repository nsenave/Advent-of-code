import os.path
import unittest
import time
import itertools


def parse_button(str_button):
    return tuple(map(int, str_button[1:-1].split(',')))

def line_split(line: str) -> tuple:
    parts = line.split(' ')
    indicator_lights = parts[0][1:-1]
    buttons = list(map(parse_button, parts[1:-1]))
    joltages = list(map(int, parts[-1][1:-1].split(',')))
    return (indicator_lights, buttons, joltages)

def parse_input(file_path: str) :
    if not os.path.exists(file_path) :
        print(f"File {file_path} not found.")
        return None
    with open(file_path, 'r') as f :
        return list(map(line_split, f.read().split('\n')))



# Press 0 button, then 1 button, then 2 buttons etc.
def ordered_inputs(buttons_number):
    """Yields lists of inputs (press button at index i or not)"""
    yield [False] * buttons_number
    for press_number in range(1, buttons_number + 1):
        for positions in itertools.combinations(range(buttons_number), press_number):
            inputs = [False] * buttons_number
            for p in positions:
                inputs[p] = True
            yield inputs

def init_lights(buttons_number):
    """Returns list of initial light values (all False i.e. off)."""
    return [False] * buttons_number

def bool_value(indicator_light: str):
    return indicator_light == '#'

def press_button(button: tuple, lights: list):
    for i in button:
        lights[i] = not lights[i]

def apply(inputs, buttons, lights):
    for press, button in zip(inputs, buttons):
        if press:
            press_button(button, lights)

def matches_indicator(lights: list, indicator_lights: str) -> bool:
    for indicator_light, light in zip(indicator_lights, lights):
        if bool_value(indicator_light) != light:
            return False
    return True

def find_min_press_number(x):
    indicator_lights, buttons, _ = x
    lights_length = len(indicator_lights)
    buttons_number = len(buttons)
    for inputs in ordered_inputs(buttons_number):
        lights = init_lights(lights_length)
        apply(inputs, buttons, lights)
        if matches_indicator(lights, indicator_lights):
            return sum(inputs)

def r1(puzzle_input, debug=False) :
    if puzzle_input is None:
        return None
    return sum(map(find_min_press_number, puzzle_input))



def create_matrix(buttons, joltages):
    n, m = len(joltages), len(buttons) + 1
    matrix = [[0 for j in range(m)] for i in range(n)]
    for j, button in enumerate(buttons):
        for i in button:
            matrix[i][j] = 1
    for i, joltage in enumerate(joltages):
        matrix[i][-1] = joltage
    return matrix, n, m

def print_matrix(matrix):
    print('\n'.join(map(str, matrix)) + '\n')

def swap_lines(matrix, m, i1, i2):
    """Swaps i1 and i2 lines of the matrix (m columns)."""
    for j in range(m):
        matrix[i1][j], matrix[i2][j] = matrix[i2][j], matrix[i1][j]

def multiply_scalar(matrix, m, i, scalar):
    """Multiplies the i-th line of the matrix (m columns) by a scalar value."""
    for j in range(m):
        matrix[i][j] *= scalar

def normalize(matrix, m, i, value):
    for j in range(m):
        matrix[i][j] //= value

def add_in_line(matrix, m, i1, i2, scalar):
    """Adds scalar times the i2 line in the i1 line of the matrix (m columns)."""
    for j in range(m):
        matrix[i1][j] = matrix[i1][j] + matrix[i2][j]*scalar

def pivot_pure(matrix, n, m):
    """General case Gauss pivot."""
    i, j = 0, 0
    while i < n and j < m :
        value = matrix[i][j]
        if value != 0:
            multiply_scalar(matrix, m, i, 1 / value)
            for i2 in range(n):
                if i2 != i:
                    add_in_line(matrix, m, i2, i, -matrix[i2][j] / matrix[i][j])
            i += 1
            j += 1
        else:
            i2 = i
            while i2 < n and matrix[i2][j] == 0:
                i2 +=1
            if i2 < n:
                swap_lines(matrix, m, i, i2)
            else :
                j += 1
    return matrix

def pivot(matrix, n, m):
    """Gauss pivot adapted for here where coefficients are all 1 or 0."""
    i, j = 0, 0
    while i < n and j < m - 1:
        value = matrix[i][j]
        if value != 0:
            normalize(matrix, m, i, value)
            for i2 in range(n):
                if i2 != i:
                    add_in_line(matrix, m, i2, i, -matrix[i2][j])
            i += 1
            j += 1
        else:
            i2 = i
            while i2 < n and matrix[i2][j] == 0:
                i2 +=1
            if i2 < n:
                swap_lines(matrix, m, i, i2)
            else :
                j += 1
    return matrix

# Notations for what follows

# A.X = B
# shape A: n, m-1
# shape X: m-1, 1
# sahpe B: n, 1
# matrix is ( A |B)

def list_unknown_indexes(matrix, m, i):
    a = [matrix[i][j] for j in range(m - 1)]
    return [j for j in range(m - 1) if a[j] != 0]

def sorted_by_length(d: dict):
    return dict(sorted(d.items(), key=(lambda item: len(item[1]))))

def create_arranged_matrix(matrix, n, m):
    """Returns a new matrix with all zeros lines removed, and equations with the least unknowns in the top."""
    unknowns = {i: list_unknown_indexes(matrix, m, i) for i in range(n)}
    unknowns = sorted_by_length(unknowns)
    arranged_matrix = []
    X = [0 for j in range(m-1)]
    resolved_lines = []
    for i in unknowns:
        unknowns_count = len(unknowns[i])
        if unknowns_count == 0:
            resolved_lines.append(i)
            continue
        if unknowns_count == 1:
            j = unknowns[i][0]
            X[j] = matrix[i][-1] // matrix[i][j] # a[j].X[j] = b
            resolved_lines.append(i)
            continue
        arranged_matrix.append([matrix[i][j] for j in range(m)])
    for i in resolved_lines:
        del unknowns[i]
    return arranged_matrix, X, list(unknowns.values())

# From here we must do something neater by looking one remaining line at a time, 
# deducing the last unknown from the others etc.

def next(inputs: list, base: int):
    length = len(inputs)
    i = length - 1
    while i >= 0:
        value = inputs[i]
        if value + 1 < base:
            inputs[i] = value + 1
            return
        else:
            inputs[i] = 0
            i -= 1

def ordered_inputs2(buttons_number):
    """Yields lists of inputs (how many times to press the button at index i)."""
    inputs = [0] * buttons_number
    yield inputs
    press_number = 1
    while True:
        next(inputs, press_number + 1)
        inputs_sum = sum(inputs)
        if inputs_sum == press_number:
            yield inputs
        if inputs_sum == 0: # reached highest number in current base
            press_number += 1

def is_solution(matrix, n, m, X):
    for i in range(n):
        b = matrix[i][-1]
        aX = 0
        for j in range(m - 1):
            aX += matrix[i][j] * X[j]
        if aX != b:
            return False
    return True

def find_min_press_solution(matrix, n, m, X, unknowns):
    indexes = set() # indexes of remaing (not resolved yet) buttons, in a flat list
    for line in unknowns:
        for j in line:
            indexes.add(j)
    indexes = list(indexes)
    buttons_number = len(indexes)
    print(buttons_number)
    return X
    for inputs in ordered_inputs2(buttons_number):
        for press, j in zip(inputs, indexes):
            X[j] = press
        if is_solution(matrix, n, m, X):
            return X

def r2(puzzle_input, debug=False) :
    if puzzle_input is None:
        return None
    res = 0
    input_length = len(puzzle_input)
    for input_line, x in enumerate(puzzle_input):
        _, buttons, joltages = x
        matrix, n, m = create_matrix(buttons, joltages)
        if debug:
            print("Matrix:")
            print_matrix(matrix)
        pivot(matrix, n, m)
        if debug:
            print("Pivoted:")
            print_matrix(matrix)
        arranged_matrix, X, unknowns = create_arranged_matrix(matrix, n, m)
        n = len(arranged_matrix)
        if debug:
            print(f"X = {X}")
            print(f"Unknowns: {unknowns}")
            print("Arranged:")
            print_matrix(arranged_matrix)
        find_min_press_solution(arranged_matrix, n, m, X, unknowns)
        if debug:
            print(f"First solution found: {X}") # (that has the lowest button press by construction)
        res += sum(X)
        print(f"{input_line + 1}/{input_length} resolved.")
    return res



class TestsOfToday(unittest.TestCase):

    def setUp(self):
        pass



if __name__ == '__main__':
    unittest.main(exit=False)

    example = parse_input('input-example.txt')
    print("Example input:")
    print(example)

    puzzle = parse_input('input.txt')

    print("--- Part One ---")
    t0 = time.time()
    print(f"Example result: {r1(example, True)}")
    print(f"Puzzle answer:  {r1(puzzle)}")
    t1 = time.time()
    print(f"Part one computed in {t1 - t0} seconds.")

    print("--- Part Two ---")
    t0 = time.time()
    print(f"Example result: {r2(example, True)}")
    print(f"Puzzle answer:  {r2(puzzle)}")
    t1 = time.time()
    print(f"Part two computed in {t1 - t0} seconds.")
