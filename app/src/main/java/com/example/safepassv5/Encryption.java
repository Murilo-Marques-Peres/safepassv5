package com.example.safepassv5;

public class Encryption {
    public boolean confirmationUpper(String sample){
        if(sample.equals(sample.toUpperCase())){
            return true;
        }else{
            return false;
        }
    }
    public String mudarLetra(String newLetter, String sample){
        if(confirmationUpper(sample)){
            newLetter = newLetter.toUpperCase();
        }else{
            newLetter= newLetter.toLowerCase();
        }
        return newLetter;
    }

    public static boolean isInteger(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    public String myEncryption(String original){
        String textSample = original;
        int sampleSize = textSample.length();
        String[] arrayAlpha = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z"};
        int contador2;
        String stringCripto = "";
        String letterSample;
        String letterAlpha;
        String letterSampleAux;
        for (int contador = 0; contador < sampleSize; contador++) {
            letterSampleAux = textSample.substring(contador, contador + 1);
            letterSample = (textSample.substring(contador, contador + 1)).toUpperCase();
            for (contador2 = 0; contador2 < 26; contador2++) {
                letterAlpha = (arrayAlpha[contador2]).toUpperCase();
                if (letterAlpha.equals(letterSample)) {
                    int alphaNumber = contador2;
                    int newAlphaNumber = 25 - alphaNumber;
                    stringCripto = stringCripto.concat(mudarLetra(arrayAlpha[newAlphaNumber],letterSampleAux));
                    //stringCripto = stringCripto.concat(arrayAlpha[newAlphaNumber].toLowerCase());
                    break;
                } else if (letterSample.equals(" ")) {
                    stringCripto = stringCripto.concat(" ");
                    break;
                } else if (contador2 == 25) {
                    stringCripto = stringCripto.concat(mudarLetra(letterSample, letterSampleAux));
                    //stringCripto = stringCripto.concat(letterSample.toLowerCase());
                    break;
                } else if(isInteger(letterSample)){
                    int myNewInt = Integer.parseInt(letterSample);
                    myNewInt = 9 - myNewInt;
                    String myNewStringInt = String.valueOf(myNewInt);
                    stringCripto = stringCripto.concat(myNewStringInt);
                    break;

                }
            }
        }
        return stringCripto;
    }
}
