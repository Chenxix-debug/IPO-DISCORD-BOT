package bot;

import API.Quotefetch;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.EmbedBuilder;
import java.util.Map;


public class Quotecommand extends ListenerAdapter {

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        if(!event.getName().equals("quote")){
            return;
        }
        String symbol = event.getOption("symbol").getAsString();

        event.deferReply().queue();

        try{
            Quotefetch quote = new Quotefetch(symbol);
            Map<String,Double> QuoteMap = quote.QuoteReturn();

            if(QuoteMap.get("Current") == 0.0){
                event.getHook().sendMessage("Stock Not Found").queue();
                return;
            }
            EmbedBuilder embed = new EmbedBuilder();
            embed.setTitle("Stock Quotes For " + symbol);
            embed.setColor(0x00AEEF);

            embed.addField("Current", String.valueOf(QuoteMap.get("Current")), true);
            embed.addField("High", String.valueOf(QuoteMap.get("High")), true);
            embed.addField("Low", String.valueOf(QuoteMap.get("Low")), true);
            embed.addField("OpenPrice", String.valueOf(QuoteMap.get("OpenPrice")), true);
            embed.addField("PreviousClose", String.valueOf(QuoteMap.get("PreviousClose")), true);

            event.getHook().sendMessageEmbeds(embed.build()).queue();


        } catch (Exception e) {
            event.getHook().sendMessage("Error").queue();
        }







    }
}
