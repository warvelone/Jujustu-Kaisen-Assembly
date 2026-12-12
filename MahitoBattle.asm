.data
    start: .asciiz "\n=== SORCERERS VS. MAHITO ===\n\n"
    todo: .asciiz "\nTodo supports the team!\n"
    yuta: .asciiz "\nYuta prepares his technique!\n"
    yuji: .asciiz "\nYuji attacks Mahito!\n"
    counter: .asciiz "\nMahito survived and counterattacks!\n"
    victory: .asciiz "\n=== VICTORY ===\nYuji, Todo, and Yuta defeated Mahito!\n"
    defeat: .asciiz "\n=== DEFEAT ===\nMahito defeated the sorcerer team!\n"
    draw: .asciiz "\n=== DRAW ===\nBoth sides survived!\n"
    finish: .asciiz "\n=== BATTLE COMPLETE ===\n"

.text

    chant start

    # Initialize character statistics
    ce $t0, 20
    ce $t1, 30
    ce $t2, 10
    ce $t3, 100
    ce $t4, 20
    ce $t5, 60
    ce $t6, 100
    ce $t7, 80
    ce $s0, 60

    # Todo supports Yuji
    chant todo
    boogiewoogie $t0, $t1

    # Yuta copies Yuji's technique
    chant yuta
    copy $t2, $t0

    # Rika supplies cursed energy
    rika $t4, $t5

    # Yuta makes a Binding Vow
    bindingvow $t6, $t4

    # Mahito attacks Yuji
    transfigure $s0, $t7

    # Yuji attacks Mahito
    chant yuji
    divergent $t0, $t3

    # Yuta amplifies his copied technique
    blackflash $t2

    # Randomized Black Flash attempt
    impact $t0, $t3

    # Check whether Mahito was defeated
    defeated $t3, team_wins

    # Mahito counterattacks
    chant counter
    transfigure $s0, $t7

    # Check whether Yuji was defeated
    defeated $t7, mahito_wins

    # Neither side was defeated
    chant draw
    defeated $zero, end_battle

team_wins:
    chant victory
    defeated $zero, end_battle

mahito_wins:
    chant defeat

end_battle:
    chant finish