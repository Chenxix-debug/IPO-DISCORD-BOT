package Main;

import bot.IPOcommand;
import bot.Quotecommand;
import java.io.IOException;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.Commands;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        String Discord_Token = "";

        JDA jda = JDABuilder.createDefault(Discord_Token).addEventListeners(new IPOcommand(), new Quotecommand()).build().awaitReady();

        jda.updateCommands().addCommands(
                Commands.slash("quote", "Get stock quotes").addOption(OptionType.STRING, "symbol", "Ticker", true),

                Commands.slash("ipo", "Get new IPOs").addOption(OptionType.STRING, "symbol", "Ticker", true)

        ).queue();

        System.out.println("Bot Is Online");
    }
}
