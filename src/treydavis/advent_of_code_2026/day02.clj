(ns treydavis.advent-of-code-2026.day02
  (:require [treydavis.util :as util]))

;; --- Day 1: ---

;; Paste puzzle description here.



(def day02-input (seq (first (util/lines 2026 2))))

(def roygbv [\r \o \y \g \b \v])
(def waypoints (cycle roygbv))

(defn distance [[s i]]
  (->> waypoints
       (drop-while #(not (= % s)))
       rest
       (take-while #(not (= % i)))
       count
       inc))

;; part 1
(->> (map vector
          (concat [\r] day02-input)
          day02-input)
     (map distance)
     (reduce +))

;; part 2
(defn best-next [available s]
  (->> available
       (map #(distance [s %]))
       (map vector available)
       (apply max-key second)
       first))

(defn dec-or-dissoc [m k]
  (let [v (dec (get m k 0))]
    (if (pos? v)
      (assoc m k v)
      (dissoc m k))))

(loop [ins-freq (frequencies day02-input)
       s        \r
       dist     0]
  (if (empty? ins-freq)
    dist
    (let [bn (best-next (keys ins-freq) s)]
      (recur
       (dec-or-dissoc ins-freq bn)
       bn
       (+ dist (distance [s bn]))))))
