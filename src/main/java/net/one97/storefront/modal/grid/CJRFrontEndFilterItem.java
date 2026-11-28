package net.one97.storefront.modal.grid;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CJRFrontEndFilterItem extends CJRFilterValue {
    private static final long serialVersionUID = 1;
    private boolean isSelected;

    @SerializedName("parent_id")
    private String mParentId;

    @SerializedName("cats")
    private List<CJRFrontEndFilterItem> mFrontEndFilterItemList = new ArrayList();
    private int fontColor = R.color.sf_color_2222222;
    private int imageSrc = -1;

    public int getFontColor() {
        return this.fontColor;
    }

    public List<CJRFrontEndFilterItem> getFrontEndFilterItemList() {
        return this.mFrontEndFilterItemList;
    }

    public int getImageSrc() {
        int i10 = this.imageSrc;
        if (i10 != -1) {
            return i10;
        }
        if (this.isSelected) {
            return !this.mFrontEndFilterItemList.isEmpty() ? R.drawable.sf_ic_cancel : R.drawable.sf_ic_selcted;
        }
        return R.drawable.sf_ic_done;
    }

    public String getParentId() {
        return this.mParentId;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setFontColor(int i10) {
        this.fontColor = i10;
    }

    public void setImageSrc(int i10) {
        this.imageSrc = i10;
    }

    public void setParentId(String str) {
        if (TextUtils.isEmpty(this.mParentId)) {
            this.mParentId = str;
        }
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }
}
