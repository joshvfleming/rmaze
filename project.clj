(defproject rmaze "1.0.0-SNAPSHOT"
  :description "FIXME: write description"
  :dependencies [[org.clojure/clojure "1.12.8"]
                 [org.clojure/data.priority-map "1.2.1"]
                 [ring/ring-core "1.15.6"]
                 [ring/ring-jetty-adapter "1.15.6"]
                 [compojure "1.7.2"]
                 [enlive "1.1.6"]
                 [org.clojure/data.json "2.5.2"]]
  :plugins [[lein-ring "0.12.6"]]
  :ring {:handler rmaze.server/app})
