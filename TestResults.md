# Test Results

I ran 12 tests in MARS-LE using JJKTests.asm to check
whether my instructions worked as intended. I compared
the register values and console output with my expected
results.

| Test | Instruction | Input | Expected | Actual | Result |
|---|---|---|---|---|---|
| 1 | ce | 50 + 20 | 70 | 70 | Pass |
| 2 | cleave | 100 HP, 25 damage | 75 HP | 75 HP | Pass |
| 3 | cleave | 10 HP, 25 damage | 0 HP | 0 HP | Pass |
| 4 | rct | 90 HP, heal 20 | 100 HP | 100 HP | Pass |
| 5 | blackflash | 20 attack power | 50 | 50 | Pass |
| 6 | infinity | 30 energy | Branch | Branch | Pass |
| 7 | infinity | 29 energy | No branch | No branch | Pass |
| 8 | domain | 50 energy, 100 HP | 0 energy, 25 HP | 0 energy, 25 HP | Pass |
| 9 | domain | 49 energy, 100 HP | No change | No change | Pass |
| 10 | bindingvow | 20 HP, 10 energy | No change | No change | Pass |
| 11 | boogiewoogie | 20, 30 | 30, 20 | 30, 20 | Pass |
| 12 | rika | 20 energy, 15 reserve | 35, 0 | 35, 0 | Pass |

## Conclusion

All 12 tests passed. I also tested situations where
damage exceeded remaining health, healing exceeded
100 HP, and characters had insufficient cursed energy.

I ran the Mahito battle multiple times and was able
to get both the victory and defeat outcomes.
