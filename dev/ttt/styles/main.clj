(ns ttt.styles.main
  "Just enough style to play the game on its development page
  (resources/public/index.html). Visitors play it at
  arootroatch.dev/tic-tac-toe, where the portfolio's Game.astro styles it."
  (:require [garden.def :refer [defstyles]]))

(defstyles screen

           [":root" {:color-scheme "light dark"}]

           [:body {:font-family "system-ui, sans-serif"
                   :text-align  "center"}]

           [:.screen :#board-wrapper {:display         "grid"
                                      :justify-content "center"
                                      :justify-items   "center"
                                      :gap             "0.625rem"}]

           ;; Inside the board buttons, a small picture of each board.
           [:.select-board-btn {:display     "flex"
                                :align-items "center"
                                :gap         "1rem"}]
           [:.three-grid {:display "grid" :grid-template-columns "repeat(3, auto)"}]
           [:.four-grid {:display "grid" :grid-template-columns "repeat(4, auto)"}]
           [:.preview-square-27 :.preview-square-20 {:width  "0.75rem"
                                                     :height "0.75rem"
                                                     :border "0.5px solid"}]

           [:.board-square {:width     "5rem"
                            :height    "5rem"
                            :font-size "3rem"}])
