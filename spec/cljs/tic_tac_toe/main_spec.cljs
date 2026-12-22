(ns tic-tac-toe.main-spec
  (:require-macros [speclj.core :refer [should= should-be-nil it describe before after with]]
                   [c3kit.wire.spec-helperc :refer [should-not-select should-select]])
  (:require
    [speclj.core]
    [reagent.dom :as rdom]
    [tic-tac-toe.main :as main]
    [tic-tac-toe.state :as state]))

(describe "main"
  (with host (js/document.createElement "div"))
  (before (state/reset-state! state/state)
          (js/document.body.appendChild @host))
  (after (rdom/unmount-component-at-node @host)
         (.remove @host))

  (it "mounts the game into the element a host page gives it"
    (main/mount @host)
    (should= 1 (.-length (.querySelectorAll @host "#app-wrapper #mode-selection"))))

  (it "leaves the heading to the host page"
    (main/mount @host)
    (should-be-nil (.querySelector @host "h1"))))
