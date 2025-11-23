package ma.projet.restclient.config;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.jaxb.JaxbConverterFactory;  // ← Nouvel import pour JAXB (remplace SimpleXML)

public class RetrofitClient {
    private static Retrofit retrofit = null;
    private static String currentFormat = null;
    private static final String BASE_URL = "http://10.0.2.2:8082/";  // IP émulateur pour serveur local (ex. Spring Boot)

    public static Retrofit getClient(String converterType) {
        // Vérifier si le Retrofit existant peut être réutilisé
        if (retrofit == null || !converterType.equals(currentFormat)) {
            currentFormat = converterType;
            Retrofit.Builder builder = new Retrofit.Builder()
                    .baseUrl(BASE_URL);

            // Ajouter le convertisseur approprié en fonction du type demandé
            if ("JSON".equals(converterType)) {
                builder.addConverterFactory(GsonConverterFactory.create());
            } else if ("XML".equals(converterType)) {
                builder.addConverterFactory(JaxbConverterFactory.create());  // ← Remplacement : JAXB au lieu de SimpleXML
            }

            retrofit = builder.build();
        }
        return retrofit;
    }
}