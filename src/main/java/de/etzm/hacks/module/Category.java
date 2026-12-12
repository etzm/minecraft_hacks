package de.etzm.hacks.module;

public enum Category {
	MOVEMENT("Bewegung"),
	RENDER("Anzeige"),
	PLAYER("Spieler"),
	WORLD("Welt");

	public final String displayName;

	Category(String displayName) {
		this.displayName = displayName;
	}
}
