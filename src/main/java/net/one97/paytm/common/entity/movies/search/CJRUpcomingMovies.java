package net.one97.paytm.common.entity.movies.search;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRUpcomingMovies extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName(CJRConstants.KEY_KEYS)
    private List<String> keys;

    @SerializedName("languageScored")
    private List<String> languageScored;

    @SerializedName("upcomingMovieData")
    private List<CJRUpcomingMoviesInfo> upcomingMovieData;

    public List<String> getKeys() {
        return this.keys;
    }

    public List<String> getLanguageScored() {
        return this.languageScored;
    }

    public List<CJRUpcomingMoviesInfo> getUpcomingMovieData() {
        return this.upcomingMovieData;
    }

    public void setKeys(List<String> list) {
        this.keys = list;
    }

    public void setLanguageScored(List<String> list) {
        this.languageScored = list;
    }

    public void setUpcomingMovieData(List<CJRUpcomingMoviesInfo> list) {
        this.upcomingMovieData = list;
    }
}
