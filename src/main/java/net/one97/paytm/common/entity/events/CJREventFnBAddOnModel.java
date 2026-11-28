package net.one97.paytm.common.entity.events;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJREventFnBAddOnModel implements IJRDataModel {

    @SerializedName("conv_fee")
    private double convFees;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f3897id;

    @SerializedName("image")
    private String image;

    @SerializedName("inventory")
    private int inventory;

    @SerializedName("item_description")
    private String itemDescription;

    @SerializedName("item_min")
    private int itemMin;

    @SerializedName("item_name")
    private String itemName;

    @SerializedName("item_params")
    private ArrayList<CJREventAddOnItemParamsModel> itemParams;

    @SerializedName("items_available")
    private int itemsAvailable;

    @SerializedName("price")
    private int price;

    @SerializedName("provider_item_id")
    private String providerItemId;

    @SerializedName("selectedQty")
    private int selectedQty = 0;

    @SerializedName("selectedSize")
    private String selectedSize = null;

    private void updateSelectedParamsToZero() {
        if (this.selectedQty <= 0) {
            ArrayList<CJREventAddOnItemParamsModel> arrayList = this.itemParams;
            if (arrayList != null && arrayList.size() > 0) {
                this.itemParams.get(0).setSelectedValue(null);
            }
            this.selectedSize = null;
        }
    }

    public void decreaseSelectedQtyByOne() {
        int i10 = this.selectedQty - 1;
        this.selectedQty = i10;
        if (i10 < 0) {
            i10 = 0;
        }
        this.selectedQty = i10;
        updateSelectedParamsToZero();
    }

    public double getConvFees() {
        return 0.0d;
    }

    public String getId() {
        return this.f3897id;
    }

    public String getImage() {
        return this.image;
    }

    public int getInventory() {
        return this.inventory;
    }

    public String getItemDescription() {
        return this.itemDescription;
    }

    public int getItemMin() {
        return this.itemMin;
    }

    public String getItemName() {
        return this.itemName;
    }

    public ArrayList<CJREventAddOnItemParamsModel> getItemParams() {
        return this.itemParams;
    }

    public int getItemsAvailable() {
        return this.itemsAvailable;
    }

    public int getPrice() {
        return this.price;
    }

    public String getProviderItemId() {
        return this.providerItemId;
    }

    public int getSelectedQty() {
        return this.selectedQty;
    }

    public String getSelectedSize() {
        return this.selectedSize;
    }

    public void increaseSelectedQtyByOne() {
        int i10 = this.selectedQty + 1;
        this.selectedQty = i10;
        int i11 = this.itemsAvailable;
        if (i10 > i11) {
            i10 = i11;
        }
        this.selectedQty = i10;
    }

    public void setConvFees(double d10) {
        this.convFees = d10;
    }

    public void setId(String str) {
        this.f3897id = str;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setInventory(int i10) {
        this.inventory = i10;
    }

    public void setItemDescription(String str) {
        this.itemDescription = str;
    }

    public void setItemMin(int i10) {
        this.itemMin = i10;
    }

    public void setItemName(String str) {
        this.itemName = str;
    }

    public void setItemParams(ArrayList<CJREventAddOnItemParamsModel> arrayList) {
        this.itemParams = arrayList;
    }

    public void setItemsAvailable(int i10) {
        this.itemsAvailable = i10;
    }

    public void setPrice(int i10) {
        this.price = i10;
    }

    public void setProviderItemId(String str) {
        this.providerItemId = str;
    }

    public void setSelectedQty(int i10) {
        this.selectedQty = i10;
        updateSelectedParamsToZero();
    }

    public void setSelectedSize(String str) {
        this.selectedSize = str;
    }
}
