(ns treydavis.advent-of-code-2026.day04
  (:require [treydavis.util :as util]))

(def day04-input (map seq (util/lines 2026 4)))

(def part1-test-input
  (map seq
       (clojure.string/split-lines "rgbrgbrgbr
?rv
o??v???y
??bg?v??
??b?????
???")))

(def roygbv-set #{\r \o \y \g \b \v})

(defn consistent? [s]
  (let [first-char (some roygbv-set s)]
    (every? #{\? first-char} s)))

(defn consistent-for-length? [s n]
  (->> (range 1 (inc n))
       (map #(take-nth n (drop (dec %) s)))
       (every? consistent?)))

(defn find-first [pred coll]
  (some #(when (pred %) %) coll))

(defn shortest-inst [s]
  (find-first #(consistent-for-length? s %)
              (range 1 (inc (count s)))))

;; part 1
(->> day04-input
     (map shortest-inst)
     (reduce +))

(->> part1-test-input
     (map shortest-inst)
     (reduce +))

;; part 2
(def part2-test-input
  (remove #{\newline}
          (seq
           "rro??
?g
?g???
??r?????
??g?
??
yy?v?o
???v
b?g??
?y??v?or
????r?o
??
?????
?r??v?r")))

(shortest-inst (mapcat conj day04-input))
