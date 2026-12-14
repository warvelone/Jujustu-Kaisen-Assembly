.data
    start: .asciiz "=== JJK-ASM TEST SUITE ===\n"
    pass6: .asciiz "Test 6: Infinity branch taken\n"
    fail6: .asciiz "Test 6: Infinity branch failed\n"
    pass7: .asciiz "Test 7: Infinity correctly not activated\n"
    fail7: .asciiz "Test 7: Unexpected Infinity activation\n"
    finish: .asciiz "=== TESTING COMPLETE ===\n"

.text

    chant start

    # Test 1: Cursed Energy
    ce $t0, 50
    ce $t0, 20

    # Test 2: Normal damage
    ce $t1, 100
    cleave $t1, 25

    # Test 3: Damage exceeding health
    ce $t2, 10
    cleave $t2, 25

    # Test 4: Healing above maximum health
    ce $t3, 90
    rct $t3, 20

    # Test 5: Black Flash multiplier
    ce $t4, 20
    blackflash $t4

    # Test 6: Infinity at threshold
    ce $t5, 30
    infinity $t5, test6_pass
    chant fail6
    defeated $zero, test7

test6_pass:
    chant pass6

test7:
    # Test 7: Infinity below threshold
    ce $t6, 29
    infinity $t6, test7_fail
    chant pass7
    defeated $zero, test8

test7_fail:
    chant fail7

test8:
    # Test 8: Sufficient energy for Domain
    ce $s0, 50
    ce $s1, 100
    domain $s0, $s1

    # Test 9: Insufficient energy for Domain
    ce $s2, 49
    ce $s3, 100
    domain $s2, $s3

    # Test 10: Insufficient HP for Binding Vow
    ce $s4, 20
    ce $s5, 10
    bindingvow $s4, $s5

    # Test 11: Boogie Woogie
    ce $t8, 20
    ce $t9, 30
    boogiewoogie $t8, $t9

    # Test 12: Limited Rika energy
    ce $s6, 20
    ce $s7, 15
    rika $s6, $s7

    chant finish