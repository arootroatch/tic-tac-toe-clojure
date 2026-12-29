(ns ttt.styles.main
  "Dresses the game in arootroatch.dev's design, so it feels like the same
  site when opened from there: deep plum with wheat in dark mode, white with
  plum in light mode, Syne Mono headings and tokens, Inter text, raised cards
  and keys, and the one plum glow that follows the pointer over the page and
  inside the cards. Follows the OS light/dark setting, as the portfolio does
  by default. The glows' registered properties and the script that moves them
  live in index.html: Garden doesn't write @property rules."
  (:refer-clojure :exclude [rem])
  (:require [garden.stylesheet :refer [at-media]]
            [ttt.styles.core :refer :all]))

;; The portfolio's palette (src/styles/global.css there).
(def plum-900 "#1b0116")
(def plum-850 "#240120")
(def plum-800 "#300128")
(def plum-700 "#4e0642")
(def wheat "#e2ca9c")
(def wheat-light "#efdfbf")
(def wheat-deep "#8f6d2f")
(def oak "#c9a567")
(def ink "#1d0a18")

(def dark-theme
  {:color-scheme        "dark"
   :--bg                plum-900
   :--bg-raised         plum-850
   :--text              "#f6edf3"
   :--text-muted        "#cdb7c6"
   :--accent            wheat
   :--accent-strong     wheat-light
   :--line              "var(--accent)"
   :--card-border       (str "color-mix(in srgb, " oak " 16%, transparent)")
   ;; The one glow color, over the page and inside the cards.
   :--glow              (str "color-mix(in srgb, " plum-700 " 30%, transparent)")
   :--raised-sheen      "linear-gradient(to bottom, rgb(255 255 255 / 0.035), transparent 45%)"
   :--raised-shadow     (str "inset 0 1px 0 rgb(255 255 255 / 0.07), "
                             "0 1px 2px rgb(0 0 0 / 0.35), "
                             "0 24px 48px -20px rgb(0 0 0 / 0.65)")
   :--key-top           (str "color-mix(in srgb, " plum-700 " 45%, " plum-850 ")")
   :--key-bottom        plum-850
   :--key-edge          "rgb(255 255 255 / 0.09)"
   :--key-shadow        "rgb(0 0 0 / 0.45)"
   ;; X takes the mode's main color and O the wheat.
   :--token-x           "var(--text)"
   :--token-o           wheat
   ;; The primary button: ivory on plum here, plum on white in light mode.
   :--button-bg         "#f6edf3"
   :--button-bg-hover   "#fff"
   :--button-text       plum-800})

(def light-theme
  {:color-scheme        "light"
   :--bg                "#fff"
   :--bg-raised         "#fff"
   :--text              ink
   :--text-muted        "#5f4a59"
   :--accent            plum-700
   :--accent-strong     plum-800
   :--card-border       "rgb(78 6 66 / 0.14)"
   :--glow              (str "color-mix(in srgb, " plum-700 " 10%, transparent)")
   :--raised-sheen      "linear-gradient(to bottom, rgb(255 255 255 / 0.6), transparent 45%)"
   :--raised-shadow     (str "inset 0 1px 0 #fff, "
                             "0 1px 2px rgb(48 1 40 / 0.08), "
                             "0 24px 48px -22px rgb(48 1 40 / 0.24)")
   :--key-top           "#fff"
   :--key-bottom        (str "color-mix(in oklab, " plum-700 " 3%, #fff)")
   :--key-edge          "#fff"
   :--key-shadow        "rgb(48 1 40 / 0.14)"
   ;; The pale wheat is too faint on white: a deeper wheat for O.
   :--token-x           plum-700
   :--token-o           wheat-deep
   :--button-bg         plum-700
   :--button-bg-hover   plum-800
   :--button-text       "#fff"})

(def font-body "'Inter', system-ui, sans-serif")
(def font-tech "'Syne Mono', ui-monospace, monospace")
(def ease-out "cubic-bezier(0.22, 1, 0.36, 1)")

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
           [:a:hover {:color "var(--accent-strong)"}]

           ;; The page's glow, following the pointer (index.html). It rests up
           ;; and to the middle, and stays there for touch and reduced motion.
           [:.pointer-glow {:position       "fixed"
                            :inset          0
                            :z-index        -1
                            :pointer-events "none"
                            :background     (str "radial-gradient(circle 32vmax at var(--page-glow-x) var(--page-glow-y), "
                                                 "var(--glow), transparent 100%), var(--bg)")
                            :transition     (str "--page-glow-x 0.9s " ease-out ", --page-glow-y 0.9s " ease-out)}]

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
           [:.wordmark-trade {:font-family font-tech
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
             ;; Lit from above, with the glow resting up and to the left; where
             ;; the pointer can follow, it shows only under the pointer.
             :background    (str "radial-gradient(ellipse 110% 90% at var(--glow-x) var(--glow-y), "
                                 "color-mix(in srgb, var(--glow) var(--glow-strength), transparent), transparent 75%), "
                                 "var(--raised-sheen), "
                                 "color-mix(in srgb, var(--bg-raised) 92%, transparent)")
             :box-shadow    "var(--raised-shadow)"
             :transition    (str "--glow-x 0.5s " ease-out ", --glow-y 0.5s " ease-out ", --glow-strength 0.4s ease")}]

           (at-media {:hover "hover" :pointer "fine" :prefers-reduced-motion "no-preference"}
                     [:.screen :#board-wrapper {:--glow-strength "0%"}])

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
             :transition    (str "transform 0.2s " ease-out ", box-shadow 0.2s, border-color 0.2s")}]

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

           ;; The board: tokens on a drafting grid, inner lines only.
           [:#board-wrapper
            [:.three-grid :.four-grid {:display               "grid"
                                       :grid-template-columns "repeat(var(--n), var(--cell))"
                                       :margin-block          "0.625rem"}]
            [:.three-grid {:--n 3 :--cell "var(--cell3)"}]
            [:.four-grid {:--n 4 :--cell "var(--cell4)"}]]

           [:.board-square {:width               "var(--cell)"
                            :height              "var(--cell)"
                            :padding             0
                            :font-family         font-tech
                            :font-size           "calc(var(--cell) * 0.62)"
                            :line-height         1
                            :color               "var(--token-x)"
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
           [:.board-square.token-o {:color "var(--token-o)"}]

           [:#restart :#reset {:font          "inherit"
                               :font-weight   600
                               :cursor        "pointer"
                               :border-radius "999px"
                               :padding       "0.7em 1.4em"
                               :margin-top    "1.5rem"
                               :transition    "background-color 0.2s, border-color 0.2s, color 0.2s"}]

           [:#restart {:justify-self "center"
                       :color        "var(--button-text)"
                       :background   "var(--button-bg)"
                       :border       "1px solid transparent"}]
           [:#restart:hover {:background "var(--button-bg-hover)"}]

           [:#reset {:color      "var(--text-muted)"
                     :background "transparent"
                     :border     "1px solid var(--card-border)"}]
           [:#reset:hover {:color        "var(--text)"
                           :border-color "var(--accent)"}]

           )
