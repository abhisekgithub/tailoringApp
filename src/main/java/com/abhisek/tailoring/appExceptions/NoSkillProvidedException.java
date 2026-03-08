package com.abhisek.tailoring.appExceptions;

public class NoSkillProvidedException extends RuntimeException{
    public NoSkillProvidedException(){
        super("No skills provided");
    }
}
