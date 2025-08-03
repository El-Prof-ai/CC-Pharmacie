package com.example.cc_pharmacie;

import java.util.List;
import java.util.Map;

public class Constructor {
    public void createBinaryCode(List<Matrix> matriceList, Map<Integer, Map<String,Integer>> animations){
        Builder builder = new Builder();
        int nbAnimations =  animations.size();
        for (int i = 1; i <= nbAnimations; i++) {
            Map<String, Integer> animation = animations.get(i);

            if (animation != null) { // Vérifier si l'animation existe
                for (Map.Entry<String, Integer> entry : animation.entrySet()) {
                    String key = entry.getKey();
                    int repetitions = entry.getValue();

                    for (int k = 0; k < repetitions; k++) {
                        builder.build(matriceList, key);
                    }
                }
            }
        }
    }
}