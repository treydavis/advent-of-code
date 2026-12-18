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

(or (vec '()) [\0])

(op-bksp [\9 \0 \1])
(op-bksp [\9])
(op-bksp [])

(defn op-ins [s n]
  (if (= s [\0]) [n] (vec (conj s n))))


(op-ins [\8 \1] \9 )
(op-ins [\8 \5] \8 )

(defn op-oct [s]
  (->> s
       op-ingest
       Long/toOctalString
       vec))

(op-oct [])

(defn op-* [s n]
  (->> s
       op-ingest
       (* n)
       str
       vec))

(op-* [] 2)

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
  ([a op-name] ((ops op-name) a)))

(tap>
 (->>
  (for [b1 buttons
        b2 buttons
        b3 buttons]
    [[b1 b2 b3]
     (->> (reduce apply-ops [\0] [b1 b2 b3])
          (apply str)
          parse-long)])

  ))

(->>
 (for [b1 test-buttons
       b2 test-buttons
       b3 test-buttons]
   [(->> (reduce apply-ops [\0] [b1 b2 b3])
         (apply str)
         parse-long)
    [b1 b2 b3]])
 (group-by first)
 (update-vals #(mapv second %))
 )

(->>
 (for [b1 buttons
       b2 buttons
       b3 buttons]
   [(->> (reduce apply-ops [\0] [b1 b2 b3])
         (apply str)
         parse-long)
    [b1 b2 b3]])
 (reduce (fn [acc [k v]]
           (update acc k (fnil conj []) v))
         {})
 )

(reductions apply-ops [\0] ["0->5" "8" "8"])

(def p (portal.api/open))

;; Register Portal as a tap> target so you can send data to it
(add-tap #'p/submit)

(->>
 (for [b1 buttons
       b2 buttons
       b3 buttons]
   [[b1 b2 b3]
    (->> (reduce apply-ops [\0] [b1 b2 b3])
         (apply str)
         parse-long)])


 )

(->>
 (for [b1 test-buttons
       b2 test-buttons
       b3 test-buttons]
   [[b1 b2 b3]
    (->> (reduce apply-ops [\0] [b1 b2 b3])
         (apply str)
         parse-long)])
 (map second)
 (reduce conj #{})
 (reduce +)
 )


(->>
 (for [b1 buttons
       b2 buttons
       b3 buttons]
   [[b1 b2 b3]
    (->> (reduce apply-ops [\0] [b1 b2 b3])
         (apply str)
         parse-long)])
 (map second)
 (reduce conj #{})
 (reduce +)
 )

(apply str [])


((ops "9")  '(\8 \1))

(reductions apply-ops '(\0) ["9" "/2" "bksp"])
