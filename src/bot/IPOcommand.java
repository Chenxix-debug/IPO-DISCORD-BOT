package bot;

import API.IPOfetch;
import ipo.IPO;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.EmbedBuilder;

public class IPOcommand extends ListenerAdapter {

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        if(!event.getName().equals("ipo")){
            return;
        }
        String symbol = event.getOption("symbol").getAsString();

        event.deferReply().queue();

        try {
            IPOfetch IPOs = new IPOfetch();
            IPO ipo = IPOs.getIPOmap().get(symbol);

            if(ipo == null){
                event.getHook().sendMessage("IPO not found").queue();
                return;
            }
            EmbedBuilder embed = new EmbedBuilder();
            embed.setTitle("IPO Data for " + symbol);
            embed.setColor(0x00AEEF);

            embed.addField("Exchange", ipo.getExchange(), true);
            embed.addField("Ticker", ipo.getTicker(), true);
            embed.addField("Name", ipo.getName(), true);
            embed.addField("Date", ipo.getDate(), true);
            embed.addField("Price", ipo.getPrice(), true);
            embed.addField("Shares", String.valueOf(ipo.getShares()), true);
            embed.addField("Stats", ipo.getStat(), true);
            embed.addField("ValueOfTotalShares", String.valueOf(ipo.getValueOfTotalShares()), true);

            event.getHook().sendMessageEmbeds(embed.build()).queue();

        } catch(Exception e) {
            event.getHook().sendMessage("Error").queue();
        }




    }
}
