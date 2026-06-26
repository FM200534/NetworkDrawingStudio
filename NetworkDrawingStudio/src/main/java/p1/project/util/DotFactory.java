package p1.project.util;

/*
 ============================================
             DOT FACTORY
 ============================================

 Zamienia dane z GUI
 na obiekt Dot.

 JavaFX

↓

double

↓

Dot

 EGZAMIN:

 Bardzo wygodny gotowiec.

 ============================================
 */

import javafx.scene.paint.Color;
import p1.project.model.Dot;

public class DotFactory {

    public static Dot create(

            double x,

            double y,

            Color color,

            double radius

    ){

        return new Dot(

                (int)x,

                (int)y,

                color.toString(),

                (int)radius

        );

    }

}

//Dot dot =
//        DotFactory.create(
//                x,
//                y,
//                color,
//                radius
//                );