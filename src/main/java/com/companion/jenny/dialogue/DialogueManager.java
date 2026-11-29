package com.companion.jenny.dialogue;

import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentString;

public final class DialogueManager {
    private static final Random RANDOM = new Random();
    private static final String[] GREETINGS = {
        "Hello! I'm happy to see you!",
        "Hey! How was your day?",
        "It's nice spending time with you.",
        "I was waiting for you!"
    };
    private static final String[] HAPPY = {
        "You always make me smile!",
        "Thank you for being so kind!",
        "I really appreciate you!",
        "You're a wonderful friend!"
    };

    private DialogueManager() {}

    public static void greet(EntityPlayer player) {
        sendRandom(player, GREETINGS);
    }

    public static void happy(EntityPlayer player) {
        sendRandom(player, HAPPY);
    }

    private static void sendRandom(EntityPlayer player, String[] lines) {
        player.sendMessage(new TextComponentString(
            "Companion: " + lines[RANDOM.nextInt(lines.length)]
        ));
    }
}
