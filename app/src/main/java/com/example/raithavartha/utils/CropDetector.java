package com.example.raithavartha.utils;

public class CropDetector {

    public static String detect(String text) {

        text = text.toLowerCase();

        if(
                text.contains("paddy")
                        ||
                        text.contains("rice")
                        ||
                        text.contains("basmati")
        ) {

            return "Paddy";
        }

        if(
                text.contains("cotton")
        ) {

            return "Cotton";
        }

        if(
                text.contains("sugarcane")
                        ||
                        text.contains("sugar")
        ) {

            return "Sugarcane";
        }

        if(
                text.contains("farming")
                        ||
                        text.contains("farmer")
                        ||
                        text.contains("crop")
                        ||
                        text.contains("agriculture")
                        ||
                        text.contains("soil")
                        ||
                        text.contains("fertilizer")
                        ||
                        text.contains("tractor")
                        ||
                        text.contains("harvest")
        ) {

            return "Agriculture";
        }

        return "Other";
    }
}
