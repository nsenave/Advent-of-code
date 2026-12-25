import os.path
import unittest
import time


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
    """Yields lists of inputs (how many times to press the button at index i)"""
    inputs = [0] * buttons_number
    yield inputs
    press_number = 1
    while True:
        next(inputs, press_number + 1)
        inputs_sum = sum(inputs)
        if inputs_sum == press_number:
            yield inputs
        if inputs_sum == 0:
            press_number += 1
            if press_number % 5 == 0:
                print(f"Now making {press_number} presses.")

def init_counters(buttons_number):
    """Returns list of initial counter values (all to 0 joltage)."""
    return [0] * buttons_number

def press_button2(button: tuple, counters: list):
    for i in button:
        counters[i] += 1

def apply2(inputs, buttons, counters):
    for press, button in zip(inputs, buttons):
        for _ in range(press):
            press_button2(button, counters)

def matches_joltages(counters: list, joltages: list) -> bool:
    for counter, joltage in zip(counters, joltages):
        if counter != joltage:
            return False
    return True

def find_min_press_number2(x):
    _, buttons, joltages = x
    joltages_length = len(joltages)
    buttons_number = len(buttons)
    for inputs in ordered_inputs2(buttons_number):
        counters = init_counters(joltages_length)
        apply2(inputs, buttons, counters)
        if matches_joltages(counters, joltages):
            return sum(inputs)

def r2(puzzle_input, debug=False) :
    if puzzle_input is None:
        return None
    #return sum(map(find_min_press_number2, puzzle_input))
    res = 0
    for i, x in enumerate(puzzle_input):
        res += find_min_press_number2(x)
        print(f"{i+1}/{len(puzzle_input)}")
    return res



class TestsOfToday(unittest.TestCase):

    def setUp(self):
        pass

    def next_str(self, str_number: str, base: int) -> str:
        inputs = list(map(int, list(str_number)))
        next(inputs, base)
        return ''.join(list(map(str, inputs)))

    def test_next(self):
        self.assertEqual('01', self.next_str('00', 2))
        self.assertEqual('10', self.next_str('01', 2))
        self.assertEqual('11', self.next_str('10', 2))
        self.assertEqual('00', self.next_str('11', 2))
        self.assertEqual('031', self.next_str('030', 4))
        self.assertEqual('100', self.next_str('033', 4))



if __name__ == '__main__':
    unittest.main(exit=False)

    example = parse_input('input-example.txt')
    print("Example input:")
    print(example)

    print("--- Part Two ---")
    t0 = time.time()
    print(f"Example result: {r2(example, True)}")
    t1 = time.time()
    print(f"Part two example computed in {t1 - t0} seconds.")
