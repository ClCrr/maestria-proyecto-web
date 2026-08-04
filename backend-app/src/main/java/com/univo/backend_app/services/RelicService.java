package com.univo.backend_app.services;

import com.univo.backend_app.models.RelicDTO;
import com.univo.backend_app.models.RewardDTO;
import com.univo.backend_app.repositories.RelicRepository;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class RelicService {


    private final RelicRepository relicRepository;


    public RelicService(RelicRepository relicRepository) {
        this.relicRepository = relicRepository;
    }



    public RelicDTO buscarRelic(String nombre) {


        try {


            String url = "https://wiki.warframe.com/w/" +
                    nombre.replace(" ", "_");


            Document document = Jsoup.connect(url)
                    .userAgent("WarframeRelicApp/1.0")
                    .timeout(10000)
                    .get();



            Element table = document.select("table.wikitable").first();


            if (table == null) {

                return new RelicDTO();

            }



            List<RewardDTO> rewards = new ArrayList<>();


            String currentRarity = "";
            double currentChance = 0;



            Elements rows = table.select("tr");



            for (int i = 1; i < rows.size() - 1; i++) {


                Elements cols = rows.get(i).select("td");


                if (cols.size() < 2) {
                    continue;
                }



                String item = cols.get(0).text();



                int ducats = Integer.parseInt(
                        cols.get(1)
                                .text()
                                .split(" ")[0]
                );



                if (cols.size() == 3) {


                    String rarityText = cols.get(2).text();


                    if (rarityText.contains("(")) {


                        currentRarity =
                                rarityText
                                        .substring(
                                                0,
                                                rarityText.indexOf("(")
                                        )
                                        .trim();



                        currentChance =
                                Double.parseDouble(
                                        rarityText
                                                .substring(
                                                        rarityText.indexOf("(") + 1,
                                                        rarityText.indexOf("%")
                                                )
                                );

                    }

                }



                rewards.add(
                        new RewardDTO(
                                item,
                                ducats,
                                currentRarity,
                                currentChance
                        )
                );


            }



            RelicDTO relic = new RelicDTO();


            relic.setName(nombre);
            relic.setEra(nombre.split(" ")[0]);
            relic.setRewards(rewards);



            // Guarda en NeonDB
            return relicRepository.save(relic);



        } catch (Exception e) {


            e.printStackTrace();

            return new RelicDTO();


        }


    }

}