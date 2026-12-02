package com.hash;

import java.util.HashSet;

public class HashProblem 
{
	private HashSet<String> studSet = new HashSet<String>();
	
	public HashSet<String> getStudSet()
	{
		return studSet;
	}
	public void setStudSet(HashSet<String> studSet)
	{
		this.studSet = studSet;
	}
	
	public void addName(String details)
	{
		String[] data = details.split(":");
		
		String name = data[1];
		
		studSet.add(name);
	}
	
	public HashSet<String> formTeam()
	{
		 HashSet<String> teamSet = new HashSet<String>();

	        for (String name : studSet) {

	            char firstLetter = name.charAt(0);

	            String house = null;

	            if (firstLetter >= 'A' && firstLetter <= 'H') 
	            {

	                house = "RED";
	            }
	            else if(firstLetter >= 'I' && firstLetter <= 'P')
	            {
	            	house = "BLUE";
	            }
	            else if(firstLetter >= 'Q' && firstLetter <= 'Z')
	            {
	            	house = "GREEN";
	            }
	            
	            teamSet.add(name + ":" + house);
	            }
	        return teamSet;
	}
}
