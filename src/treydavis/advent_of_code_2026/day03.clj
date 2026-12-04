(ns treydavis.advent-of-code-2026.day01
  (:require [treydavis.util :as util]))

;; --- Day 1: ---

;; Paste puzzle description here.

(def day03-input (vec (map vec (util/lines 2026 3))))

(def test-input [[\# \. \# \. \#]
                 [\. \. \. \. \.]
                 [\# \. \# \. \#]
                 [\. \. \. \. \.]
                 [\# \. \# \. \#]])

(defn is-tree? [grid [x y]]
  (= \# (get-in grid [x y])))

(comment
  (is-tree? test-input [0 2]))
;;

(defn square-coords [x y d]
  [[x y] [x (+ d y)] [(+ d x) y] [(+ d x) (+ d y)]])

(defn tree-square? [grid coords]
  (every? (partial is-tree? grid) coords))

(comment
  (tree-square? test-input (square-coords 1 1 3)))

(defn all-squares [m n]
  (for [x (range m)
        y (range n)
        l (range 1  (- m x))]
    (square-coords x y l)))

(let [grid day03-input
      m (count grid)
      n (count (get-in grid [0]))]
  (->> (all-squares m n)
       (map (partial tree-square? grid))
       (map {false 0 true 1})
       (reduce +)))


; part 2
(defn square-coords-angle [x y l a]
  [[x y]
   [(- x a) (+ y l)]
   [(+ x l) (+ y a)]
   [(+ x l (- a)) (+ y l a)]])

(defn all-squares-angle [m n]
  (for [x (range m)
        y (range n)
        l (range 1 (min (- m x) (- n y)))
        a (range 0 (inc (min x (- (dec n) (+ y l)))))]
    (square-coords-angle x y l a)))

(let [grid day03-input
      m (count grid)
      n (count (get-in grid [0]))]
  (->> (all-squares-angle m n)
       (map (partial tree-square? grid))
       (map {false 0 true 1})
       (reduce +)))

(comment

  (def dot-palette
    ["#ef4444"                            ; red
     "#f97316"                            ; orange
     "#eab308"                            ; yellow
     "#22c55e"                            ; green
     "#06b6d4"                            ; cyan
     "#3b82f6"                            ; blue
     "#a855f7"                            ; purple
     "#ec4899"                            ; pink
     ])

  (defn tap-dot-grid
    "Renders a grid of width x height grey dots in Portal, coloring [x y] `coords`
   in order from `palette` (x = horizontal, y = vertical)."
    ([width height] (tap-dot-grid width height [] dot-palette))
    ([width height coords] (tap-dot-grid width height coords dot-palette))
    ([width height coords palette]
     (let [coord->color (zipmap coords (cycle palette))
           spacing      28
           pad          24
           svg-w        (+ (* 2 pad) (* (max 0 (dec width)) spacing))
           svg-h        (+ (* 2 pad) (* (max 0 (dec height)) spacing))]
       (tap>
        (with-meta
          [:svg {:width   svg-w
                 :height  svg-h
                 :viewBox (str "0 0 " svg-w " " svg-h)
                 :style   {:background "#1a1a1a" :border-radius "6px"}}
           (for [y (range height)
                 x (range width)]
             (let [color (coord->color [x y])]
               [:circle {:key  (str x "-" y)
                         :cx   (+ pad (* x spacing))
                         :cy   (+ pad (* y spacing))
                         :r    (if color 6 4)
                         :fill (or color "#6b7280")}
                [:title (str "[" x " " y "]")]]))]
          {:portal.viewer/default :portal.viewer/hiccup})))))


  (doseq [s (all-squares-angle 4 4)]
    (tap-dot-grid 4 4 s)))
