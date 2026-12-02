(ns treydavis.advent-of-code-2025.day01
  (:require [treydavis.util :as util]))

;; The safe has a dial with only an arrow on it; around the dial are the numbers 0 through 99 in order. As you turn the dial, it makes a small click noise as it reaches each number.

;; The attached document (your puzzle input) contains a sequence of rotations, one per line, which tell you how to open the safe. A rotation starts with an L or R which indicates whether the rotation should be to the left (toward lower numbers) or to the right (toward higher numbers). Then, the rotation has a distance value which indicates how many clicks the dial should be rotated in that direction.

;; So, if the dial were pointing at 11, a rotation of R8 would cause the dial to point at 19. After that, a rotation of L19 would cause it to point at 0.

;; Because the dial is a circle, turning the dial left from 0 one click makes it point at 99. Similarly, turning the dial right from 99 one click makes it point at 0.

;; So, if the dial were pointing at 5, a rotation of L10 would cause it to point at 95. After that, a rotation of R5 could cause it to point at 0.

;; The dial starts by pointing at 50.

;; You could follow the instructions, but your recent required official North Pole secret entrance security training seminar taught you that the safe is actually a decoy. The actual password is the number of times the dial is left pointing at 0 after any rotation in the sequence.

;; For example, suppose the attached document contained the following rotations:

;; L68
;; L30
;; R48
;; L5
;; R60
;; L55
;; L1
;; L99
;; R14
;; L82
;; Following these rotations would cause the dial to move as follows:

;; The dial starts by pointing at 50.
;; The dial is rotated L68 to point at 82.
;; The dial is rotated L30 to point at 52.
;; The dial is rotated R48 to point at 0.
;; The dial is rotated L5 to point at 95.
;; The dial is rotated R60 to point at 55.
;; The dial is rotated L55 to point at 0.
;; The dial is rotated L1 to point at 99.
;; The dial is rotated L99 to point at 0.
;; The dial is rotated R14 to point at 14.
;; The dial is rotated L82 to point at 32.
;; Because the dial points at 0 a total of three times during this process, the password in this example is 3.

(def day01-input (util/lines 2025 1))

(def example-input
  ["L68"
   "L30"
   "R48"
   "L5"
   "R60"
   "L55"
   "L1"
   "L99"
   "R14"
   "L82"])

(defn parse-rotation [rotation-str]
  [(first rotation-str)
   (parse-long (subs rotation-str 1))])

(parse-rotation "L68")

(defn rotate-dial [current-position [direction distance]]
  (let [new-position (case direction
                       \L (mod (- current-position distance) 100)
                       \R (mod (+ current-position distance) 100))]
    new-position))

;; So, if the dial were pointing at 11, a rotation of R8 would cause the dial to point at 19. After that, a rotation of L19 would cause it to point at 0.
(rotate-dial 11 (parse-rotation "R8"))
(-> 11
    (rotate-dial (parse-rotation "R8"))
    (rotate-dial (parse-rotation "L19")))

;; Because the dial is a circle, turning the dial left from 0 one click makes it point at 99. Similarly, turning the dial right from 99 one click makes it point at 0.
(rotate-dial 0 (parse-rotation "L1"))
(rotate-dial 99 (parse-rotation "R1"))

;; The dial starts by pointing at 50.
;; The dial is rotated L68 to point at 82.
;; The dial is rotated L30 to point at 52.
;; The dial is rotated R48 to point at 0.
;; The dial is rotated L5 to point at 95.
;; The dial is rotated R60 to point at 55.
;; The dial is rotated L55 to point at 0.
;; The dial is rotated L1 to point at 99.
;; The dial is rotated L99 to point at 0.
;; The dial is rotated R14 to point at 14.
;; The dial is rotated L82 to point at 32.
(def expected-positions
  [50 82 52 0 95 55 0 99 0 14 32])
(= expected-positions
   (->> example-input
        (map parse-rotation)
        (reductions rotate-dial 50)))

(= 3
   (->> example-input
        (map parse-rotation)
        (reductions rotate-dial 50)
        (filter zero?)
        count))

(->> day01-input
     (map parse-rotation)
     (reductions rotate-dial 50)
     (filter zero?)
     count)
