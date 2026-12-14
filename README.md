# Jujutsu Kaisen Assembly (JJK-ASM)

## Overview

JJK-ASM is a custom assembly language inspired by Jujutsu Kaisen, developed using Java and MARS-LE for my CS 240 final project. The language features 16 custom instructions that allow users to simulate battles through cursed techniques, health management, cursed energy, conditional branching, and randomized attacks.

## Project Files

- `JujutsuKaisen.java` - Custom language implementation
- `JujutsuKaisen.jar` - Compiled assembly language
- `ShinjukuBattle.asm` - Gojo vs. Sukuna demonstration
- `MahitoBattle.asm` - Yuji, Todo, and Yuta vs. Mahito demonstration
- `JJKTests.asm` - Assembly program containing 12 test cases
- `TEST_RESULTS.md` - Expected and actual test results


## Demonstrations

- **Battle of Shinjuku:** Demonstrates combat, healing, conditional defense, and victory conditions.
- **Sorcerers vs. Mahito:** Demonstrates register manipulation, resource management, and randomized Black Flash attacks that determine the battle's outcome.

## How to Run

1. Download MARS-LE from https://github.com/johnaedelman/MARS-LE.
2. Place JujutsuKaisen.jar in `mars/mips/instructions/customlangs/`.
3. Open Mars.jar and select Jujutsu Kaisen Assembly under Tools.
4. Disable delayed branching and assembling all files in the directory.
5. Open either battle .asm file, assemble, and run.

## Testing

Run JJKTests.asm to test the language. All 12 tests passed, including normal and edge cases. Results are available in TEST_RESULTS.md.


## Acknowledgments

Built using John A. Edelman's MARS-LE framework and inspired by the Dragon Ball Assembly example demonstrated in class.

Inspired by Jujutsu Kaisen and its characters created by Gege Akutami.

## Author

Kristopher Jordan Abalos
CS 240 - Final Project
