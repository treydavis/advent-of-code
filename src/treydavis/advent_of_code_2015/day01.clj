(ns treydavis.advent-of-code-2015.day01
  (:require [clojure.java.io :as io]))


;; Santa is trying to deliver presents in a large apartment building, but he can't find the right floor - the directions he got are a little confusing. He starts on the ground floor (floor 0) and then follows the instructions one character at a time.
;;
;; An opening parenthesis, (, means he should go up one floor, and a closing parenthesis, ), means he should go down one floor.
;;
;; The apartment building is very tall, and the basement is very deep; he will never find the top or bottom floors.
;;
;; For example:
;;
;; (()) and ()() both result in floor 0.
;; ((( and (()(()( both result in floor 3.
;; ))((((( also results in floor 3.
;; ()) and ))( both result in floor -1 (the first basement level).
;; ))) and )())()) both result in floor -3.
;; To what floor do the instructions take Santa?


(def day01-input (slurp (io/resource "2015/day01-input")))

(def symbol-lookup
  {\( 1
   \) -1})

(symbol-lookup \()
(symbol-lookup \))

(defn floor-finder [input]
  (reduce + (keep symbol-lookup input)))


(->> "(())"
     (keep symbol-lookup)
     (reductions +))

(last (keep symbol-lookup day01-input))
(last (map symbol-lookup day01-input))

;; Examples as equality expectations:
(= 0 (floor-finder "(())"))
(= 0 (floor-finder "()()"))
(= 3 (floor-finder "((("))
(= 3 (floor-finder "(()(()("))
(= 3 (floor-finder "))((((("))
(= -1 (floor-finder "())"))
(= -1 (floor-finder "))("))
(= -3 (floor-finder ")))"))
(= -3 (floor-finder ")())())"))

(floor-finder day01-input)


;; --- Part Two ---
;;
;; Now, given the same instructions, find the position of the first character that causes him to enter the basement (floor -1). The first character in the instructions has position 1, the second character has position 2, and so on.
;;
;; For example:
;;
;; ) causes him to enter the basement at character position 1.
;; ()()) causes him to enter the basement at character position 5.

(defn enter-basement-index [input]
  (->> input
       (keep symbol-lookup)
       (reductions +)
       (take-while #(>= % 0))
       count
       inc))

(->> "()())"
     (keep symbol-lookup)
     (reductions +)
     (take-while #(>= % 0))
     count
     inc)

(reduce + 1 (keep symbol-lookup "()())"))


(= 1 (enter-basement-index ")"))
(= 5 (enter-basement-index "()())"))

(enter-basement-index day01-input)
