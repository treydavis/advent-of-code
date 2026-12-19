(ns treydavis.advent-of-code-2026.day05
  (:require [treydavis.util :as util]))

(def day05-input-raw "[bksp] [9] [oct] [*6] [8] [/2] [*7] [1->9] [0->5]")

(def buttons
  (->> day05-input-raw
       (re-seq #"\[([^\]]+)\]")
       (map second)))

(def test-buttons
  (->> "[9] [*9] [/2] [1->9] [oct] [bksp]"
       (re-seq #"\[([^\]]+)\]")
       (map second)))

(defn op-ingest [s]
  (->> s
       (apply str)
       parse-long
       (#(or % 0))))

(defn op-bksp [s]
  (let [o (vec (drop-last 1 s))]
    (if (empty? o)
      [\0]
      o)))

(defn op-ins [s n]
  (if (= s [\0]) [n] (vec (conj s n))))

(defn op-oct [s]
  (->> s
       op-ingest
       Long/toOctalString
       vec))

(defn op-* [s n]
  (->> s
       op-ingest
       (* n)
       str
       vec))

(defn op-div [s n]
  (->> s
       op-ingest
       (#(/ % n))
       int
       str
       vec))

(def ops
  {"bksp" op-bksp
   "9" #(op-ins % \9)
   "8" #(op-ins % \8)
   "oct" op-oct
   "*6" #(op-* % 6)
   "*7" #(op-* % 7)
   "*9" #(op-* % 9)
   "/2" #(op-div % 2)
   "1->9" (partial replace {\1 \9})
   "0->5" (partial replace {\0 \5})})

(defn apply-ops
  ([a op-name]
   (let [result ((ops op-name) a)]
     (if (> (count result) 4)
       a
       result))))

(defn press-all-buttons [buttons states]
  (set (for [s states
             b buttons]
         (apply-ops s b))))

(defn part-1-solution [buttons]
  (->> #{[\0]}
       (iterate (partial press-all-buttons buttons))
       (#(nth % 3))
       (map #(parse-long (apply str %)))
       (reduce conj #{})
       (reduce +)))

(defn part-2-solution [buttons]
  (->> #{[\0]}
       (iterate (partial press-all-buttons buttons))
       (partition 2 1)
       (some (fn [[prev curr]] (when (= prev curr) curr)))
       (map #(parse-long (apply str %)))
       (reduce conj #{})
       (reduce +)))
