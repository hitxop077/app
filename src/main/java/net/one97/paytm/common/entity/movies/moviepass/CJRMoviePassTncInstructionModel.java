package net.one97.paytm.common.entity.movies.moviepass;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRMoviePassTncInstructionModel extends CJRMoviePassBaseInstructionClass {

    @SerializedName("instructionsData")
    private List<String> instructionsData;

    public List<String> getInstructionsData() {
        return this.instructionsData;
    }
}
