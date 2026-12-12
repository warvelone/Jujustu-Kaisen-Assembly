.data
    start: .asciiz "\n=== BATTLE OF SHINJUKU ===\n\n"
    slash: .asciiz "Sukuna used Cleave!\n"
    heal: .asciiz "Gojo used Reverse Cursed Technique!\n"
    block: .asciiz "Infinity blocked Sukuna's attack!\n"
    hit: .asciiz "Infinity failed!\n"
    hollow: .asciiz "Gojo created Hollow Purple!\n"
    finalattack: .asciiz "Gojo launches Hollow Purple!\n"
    gojo_win: .asciiz "\n=== VICTORY ===\nGojo defeated Sukuna!\n"
    sukuna_win: .asciiz "\n=== DEFEAT ===\nSukuna defeated Gojo!\n"
    draw: .asciiz "\n=== DRAW ===\nBoth sorcerers survived!\n"
    finish: .asciiz "\n=== BATTLE COMPLETE ===\n"

.text

    chant start

    # Initialize character statistics
    ce $t0, 80
    ce $t1, 100
    ce $t2, 100
    ce $t3, 30
    ce $t4, 40

    # Sukuna attacks Gojo
    cleave $t1, 20
    cleave $t1, 20
    chant slash

    defeated $t1, sukuna_wins

    # Gojo restores health
    rct $t1, 25
    chant heal

    # Infinity checks cursed energy
    infinity $t0, blocked

    chant hit
    cleave $t1, 20
    defeated $t1, sukuna_wins
    defeated $zero, counterattack

blocked:
    chant block

counterattack:

    # Combine Blue and Red
    purple $t3, $t4
    chant hollow

    # Gojo activates Domain Expansion
    domain $t0, $t2
    defeated $t2, gojo_wins

    # Gojo launches Hollow Purple
    chant finalattack
    cleave $t2, 25

    defeated $t2, gojo_wins

    chant draw
    defeated $zero, end_battle

gojo_wins:
    chant gojo_win
    defeated $zero, end_battle

sukuna_wins:
    chant sukuna_win

end_battle:
    chant finish