(ns treydavis.advent-of-code-2015.day02
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

;; --- Day 2: I Was Told There Would Be No Math ---

;; The elves are running low on wrapping paper, and so they need to submit an order for more. They have a list of the dimensions (length l, width w, and height h) of each present, and only want to order exactly as much as they need.

;; Fortunately, every present is a box (a perfect right rectangular prism), which makes calculating the required wrapping paper for each gift a little easier: find the surface area of the box, which is 2*l*w + 2*w*h + 2*h*l. The elves also need a little extra paper for each present: the area of the smallest side.

;; For example:

;; A present with dimensions 2x3x4 requires 2*6 + 2*12 + 2*8 = 52 square feet of wrapping paper plus 6 square feet of slack, for a total of 58 square feet.
;; A present with dimensions 1x1x10 requires 2*1 + 2*10 + 2*10 = 42 square feet of wrapping paper plus 1 square foot of slack, for a total of 43 square feet.
;; All numbers in the elves' list are in feet. How many total square feet of wrapping paper should they order?

(def day02-input
  (->> (io/resource "2015/day02-input")
       slurp
       str/split-lines))

;; first, split the dimensions
(let [dimensions-str "2x3x4"]
  (str/split dimensions-str #"x"))

;; next, convert to numbers
(let [dimensions-str "2x3x4"]
  (map #(Integer/parseInt %) (str/split dimensions-str #"x")))
(defn dimensions-from-str [dimensions-str]
  (map #(Integer/parseInt %) (str/split dimensions-str #"x")))

(defn wrapping-paper-needed [dimensions-str]
  (let [[l w h] (dimensions-from-str dimensions-str)
        [lw wh hl] [(* l w)
                    (* w h)
                    (* h l)]
        smallest-side-area (min lw wh hl)]
    (+ (* 2 lw) (* 2 wh) (* 2 hl) smallest-side-area)))

;; examples as equality expectations:
(= 58 (wrapping-paper-needed "2x3x4"))
(= 43 (wrapping-paper-needed "1x1x10"))

;; now sum it all up
(->> day02-input
     (map wrapping-paper-needed)
     (reduce +))

;; --- Part Two ---

;; The elves are also running low on ribbon. Ribbon is all the same width, so they only have to worry about the length they need to order, which they would again like to be exact.

;; The ribbon required to wrap a present is the shortest distance around its sides, or the smallest perimeter of any one face. Each present also requires a bow made out of ribbon as well; the feet of ribbon required for the perfect bow is equal to the cubic feet of volume of the present. Don't ask how they tie the bow, though; they'll never tell.

;; For example:

;; A present with dimensions 2x3x4 requires 2+2+3+3 = 10 feet of ribbon to wrap the present plus 2*3*4 = 24 feet of ribbon for the bow, for a total of 34 feet.
;; A present with dimensions 1x1x10 requires 1+1+1+1 = 4 feet of ribbon to wrap the present plus 1*1*10 = 10 feet of ribbon for the bow, for a total of 14 feet.
;; How many total feet of ribbon should they order?

(defn ribbon-needed [dimensions-str]
  (let [[l w h] (dimensions-from-str dimensions-str)
        perimeters [(+ (* 2 l) (* 2 w))
                    (+ (* 2 w) (* 2 h))
                    (+ (* 2 h) (* 2 l))]
        smallest-perimeter (apply min perimeters)
        bow-length (* l w h)]
    (+ smallest-perimeter bow-length)))

;; examples as equality expectations:
(= 34 (ribbon-needed "2x3x4"))
(= 14 (ribbon-needed "1x1x10"))

;; now sum it all up
(->> day02-input
     (map ribbon-needed)
     (reduce +))