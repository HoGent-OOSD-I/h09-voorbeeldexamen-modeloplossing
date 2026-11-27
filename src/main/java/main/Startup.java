package main;

import cui.TheVoiceApp;
import domein.DomeinController;

public class Startup {

    static void main() {
        new TheVoiceApp(new DomeinController()).start();
    }
}
