package com.tco.misc;

import java.util.ArrayList;

public class People extends ArrayList<Person> {

  public People() {

    add(person1());
    add(person2());
    add(person3());
    add(person4());
    add(person5());
  }

  Person person1() {

    final String name = "Aidan Headley";
    final String netid = "aidanch2";
    final String hometown = "Aurora";
    final String bio = "Hey, Im Aidan Headley a 3rd year computer science student at CSU. My favorite programming language (for the moment) is C++. Outside of campus I enjoy going to the gym, playing video games, and the occasional ski day.";

    return new Person(name, netid, hometown, bio);
  }

  Person person2() {
    final String name = "Adelle Ferris";
    final String netid = "adelleva";
    final String hometown = "Centennial";
    final String bio = "Hey I'm Adelle Ferris, I am a dual-major in Computer Science and Finance and I am in my third year at CSU. My favourite programming language is Java and outside of classes I enjoy being outdoors, working out, cooking, and baking.";

    return new Person(name, netid, hometown, bio);
  }

  Person person3() {
    final String name = "Emma Ho";
    final String netid = "gilberte";
    final String hometown = "Westminster";
    final String bio = "Hi, I'm Emma! I am a Computer Science major and I am in my senior year. My favorite programming language is Python, and outside of school I enjoy hiking and spending time outdoors.";

    return new Person(name, netid, hometown, bio);
  }

  Person person4() {
    final String name = "Team Member name";
    final String netid = "Team Member netid";
    final String hometown = "Team Member Hometown";
    final String bio = "I'm a senior at Colorado State University pursuing a bachelor's degree in Computer Science with a concentration in Artificial Intelligence and Machine Learning, along with a minor in Mathematics (Graduating May 2025). I'm passionate about solving complex problems, designing efficient algorithms, and being part of a new frontier in Computer Science. Outside of ML and CS hobby projects, I like to make music, go to the gym, and travel.";

    return new Person(name, netid, hometown, bio);
  }

  Person person5() {
    final String name = "Team Member name";
    final String netid = "Team Member netid";
    final String hometown = "Team Member Hometown";
    final String bio = "Team Member bio";

    return new Person(name, netid, hometown, bio);
  }

}
