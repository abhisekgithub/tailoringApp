package com.abhisek.tailoring.appExceptions;

public class SkillNotFoundException extends RuntimeException{
    public SkillNotFoundException(String skill){
        super("Requested skill - " + skill +" not found" );
    }
}
