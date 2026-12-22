(ns ttt.styles.main
  "Dresses the game in arootroatch.dev's design, so it feels like the same
  site when opened from there: deep plum and magenta, Syne Mono headings,
  Inter text, hand-lettered tokens on a drafting grid, and raised cards and
  keys. Follows the OS light/dark setting, as the portfolio does by default."
  (:refer-clojure :exclude [rem])
  (:require [garden.stylesheet :refer [at-media]]
            [ttt.styles.core :refer :all]))

(def dark-theme
  {:color-scheme  "dark"
   :--bg          "#1b0116"
   :--bg-raised   "#240120"
   :--text        "#f6edf3"
   :--text-muted  "#cdb7c6"
   :--accent      "#e04fb8"
   :--line        "#c2259e"
   :--card-border "rgb(236 134 207 / 0.16)"
   :--teal        "#5cc6dc"
   :--glow        "rgb(224 79 184 / 0.13)"
   :--sheen       "rgb(255 255 255 / 0.035)"
   :--card-shadow (str "inset 0 1px 0 rgb(255 255 255 / 0.07), "
                       "0 1px 2px rgb(0 0 0 / 0.35), "
                       "0 24px 48px -20px rgb(0 0 0 / 0.65)")
   :--key-top     "color-mix(in srgb, #4e0642 45%, #240120)"
   :--key-bottom  "#240120"
   :--key-edge    "rgb(255 255 255 / 0.09)"
   :--key-shadow  "rgb(0 0 0 / 0.45)"})

(def light-theme
  {:color-scheme  "light"
   :--bg          "#fbf6f9"
   :--bg-raised   "#fff"
   :--text        "#1d0a18"
   :--text-muted  "#5f4a59"
   :--accent      "#a01d86"
   :--line        "#c2259e"
   :--card-border "rgb(160 29 134 / 0.16)"
   :--teal        "#0b6f86"
   :--glow        "rgb(194 37 158 / 0.14)"
   :--sheen       "rgb(255 255 255 / 0.6)"
   :--card-shadow (str "inset 0 1px 0 #fff, "
                       "0 1px 2px rgb(125 20 104 / 0.08), "
                       "0 24px 48px -22px rgb(125 20 104 / 0.28)")
   :--key-top     "#fff"
   :--key-bottom  "#f2e4ed"
   :--key-edge    "#fff"
   :--key-shadow  "rgb(125 20 104 / 0.22)"})

(def font-body "'Inter', system-ui, sans-serif")
(def font-tech "'Syne Mono', ui-monospace, monospace")
(def font-hand "'Architects Daughter', 'Comic Sans MS', cursive")

(def space-l "clamp(2rem, 1.6rem + 2vw, 3rem)")

(def key-shadow
  (str "inset 0 1px 0 var(--key-edge), "
       "0 1px 2px var(--key-shadow), "
       "0 6px 14px -6px var(--key-shadow)"))

(def key-shadow-hover
  (str "inset 0 1px 0 var(--key-edge), "
       "0 2px 4px var(--key-shadow), "
       "0 8px 16px -10px color-mix(in srgb, var(--accent) 35%, transparent)"))

(defstyles screen

           [:* :*:before :*:after {:box-sizing "border-box"}]

           [":root" (merge dark-theme
                         {:--cell3 "clamp(4.5rem, 22vw, 6.5rem)"
                          :--cell4 "clamp(3.6rem, 17vw, 5rem)"})]

           (at-media {:prefers-color-scheme "light"}
                     [":root" light-theme])

           [:body {:margin                 0
                   :min-height             "100vh"
                   :display                "flex"
                   :flex-direction         "column"
                   :align-items            "center"
                   :padding                "1.5rem 1.25rem 4rem"
                   :background             "var(--bg)"
                   :color                  "var(--text)"
                   :font-family            font-body
                   :font-size              "1.05rem"
                   :line-height            1.65
                   :text-align             "center"
                   :-webkit-font-smoothing "antialiased"}]

           [:a {:color                 "var(--accent)"
                :text-underline-offset "0.18em"}]

           [":focus-visible" {:outline        "2px solid var(--accent)"
                              :outline-offset "3px"
                              :border-radius  "4px"}]

           ;; The portfolio's wordmark, linking back to it.
           [:.site-header {:width         "min(100%, 72rem)"
                           :display       "flex"
                           :margin-bottom "1rem"}]
           [:.wordmark {:display         "grid"
                        :line-height     1.05
                        :text-align      "left"
                        :text-decoration "none"
                        :color           "var(--text)"}]
           [:.wordmark-name {:font-family font-tech
                             :font-size   "1.2rem"}]
           [:.wordmark-trade {:font-family font-hand
                              :font-size   "0.85rem"
                              :color       "var(--accent)"}]

           [:h1 :h2 {:font-family font-tech
                     :font-weight 400
                     :line-height 1.1
                     :margin      0
                     :text-wrap   "balance"}]

           [:h1 {:font-size     "clamp(2.1rem, 1.5rem + 2.8vw, 3.2rem)"
                 :margin-bottom "1.5rem"}]

           [:h2 {:font-size     "clamp(1.2rem, 1.1rem + 0.45vw, 1.45rem)"
                 :margin-bottom "1rem"}]

           ;; The game's heading sits above a raised card holding each screen,
           ;; one height for all of them so the card doesn't jump.
           [:#app {:width "min(100%, 34rem)"}]

           [:#app-wrapper {:display       "grid"
                           :justify-items "center"}]

           [:.screen :#board-wrapper
            {:display       "grid"
             :justify-items "stretch"
             :align-content "center"
             :gap           "0.625rem"
             :width         "100%"
             :min-height    "calc(4 * var(--cell4) + 10rem + 3rem)"
             :padding       "1.5rem"
             :border        "1px solid var(--card-border)"
             :border-radius "14px"
             :background    (str "radial-gradient(ellipse 110% 90% at 30% 25%, var(--glow), transparent 75%), "
                                 "linear-gradient(to bottom, var(--sheen), transparent 45%), "
                                 "var(--bg-raised)")
             :box-shadow    "var(--card-shadow)"}]

           [:#board-wrapper {:justify-items "center"}]

           [:#play-heading {:margin-bottom "0.625rem"}]

           ;; Mode, board and level choices: raised keys.
           [:.selection-btn :.select-board-btn
            {:font          "inherit"
             :font-weight   600
             :color         "var(--text)"
             :background    "linear-gradient(to bottom, var(--key-top), var(--key-bottom))"
             :border        "1px solid var(--card-border)"
             :border-radius "10px"
             :padding       "0.8rem 1rem"
             :cursor        "pointer"
             :box-shadow    key-shadow
             :transition    "transform 0.2s cubic-bezier(0.22, 1, 0.36, 1), box-shadow 0.2s, border-color 0.2s"}]

           [:.selection-btn:hover :.select-board-btn:hover
            {:border-color "var(--accent)"
             :box-shadow   key-shadow-hover}]

           [:.selection-btn:active :.select-board-btn:active
            {:box-shadow "inset 0 2px 4px var(--key-shadow)"}]

           (at-media {:prefers-reduced-motion "no-preference"}
                     [:.selection-btn:hover :.select-board-btn:hover {:transform "translateY(-2px)"}]
                     [:.selection-btn:active :.select-board-btn:active {:transform           "translateY(1px)"
                                                                        :transition-duration "0.05s"}])

           [:.select-board-btn {:display         "flex"
                                :align-items     "center"
                                :justify-content "center"
                                :gap             "1rem"}]

           [:.select-board-btn
            [:.three-grid :.four-grid {:display "grid"
                                       :border  "1px solid var(--line)"}]
            [:.three-grid {:grid-template-columns "repeat(3, 1fr)"}]
            [:.four-grid {:grid-template-columns "repeat(4, 1fr)"}]]

           [:.preview-square-27 :.preview-square-20 {:display "block"
                                                     :border  "0.5px solid var(--line)"}]
           [:.preview-square-27 {:width "0.9rem" :height "0.9rem"}]
           [:.preview-square-20 {:width "0.675rem" :height "0.675rem"}]

           ;; The board: hand-drawn tokens on a drafting grid, inner lines only.
           [:#board-wrapper
            [:.three-grid :.four-grid {:display               "grid"
                                       :grid-template-columns "repeat(var(--n), var(--cell))"
                                       :margin-block          "0.625rem"}]
            [:.three-grid {:--n 3 :--cell "var(--cell3)"}]
            [:.four-grid {:--n 4 :--cell "var(--cell4)"}]]

           [:.board-square {:width               "var(--cell)"
                            :height              "var(--cell)"
                            :padding             0
                            :font-family         font-hand
                            :font-size           "calc(var(--cell) * 0.62)"
                            :line-height         1
                            :color               "var(--accent)"
                            :background          "transparent"
                            :border              "0 solid var(--line)"
                            :border-right-width  "1.5px"
                            :border-bottom-width "1.5px"
                            :cursor              "pointer"
                            :transition          "background-color 0.2s"}]

           [".three-grid .board-square:nth-child(3n)"
            ".four-grid .board-square:nth-child(4n)" {:border-right-width 0}]

           [".three-grid .board-square:nth-child(n+7)"
            ".four-grid .board-square:nth-child(n+13)" {:border-bottom-width 0}]

           [".board-square:not(:disabled):hover"
            {:background "color-mix(in srgb, var(--accent) 10%, transparent)"}]

           [:.board-square:disabled {:cursor "default"}]
           [:.board-square:focus-visible {:outline-offset "-4px"}]
           [:.board-square.token-o {:color "var(--teal)"}]

           [:#restart :#reset {:font          "inherit"
                               :font-weight   600
                               :cursor        "pointer"
                               :border-radius "999px"
                               :padding       "0.7em 1.4em"
                               :margin-top    "1.5rem"
                               :transition    "background-color 0.2s, border-color 0.2s, color 0.2s"}]

           [:#restart {:justify-self "center"
                       :color        "#fff"
                       :background   "#c2259e"
                       :border       "1px solid transparent"}]
           [:#restart:hover {:background "#a01d86"}]

           [:#reset {:color      "var(--text-muted)"
                     :background "transparent"
                     :border     "1px solid var(--card-border)"}]
           [:#reset:hover {:color        "var(--text)"
                           :border-color "var(--accent)"}]

           )
