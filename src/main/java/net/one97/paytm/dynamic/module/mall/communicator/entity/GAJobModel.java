package net.one97.paytm.dynamic.module.mall.communicator.entity;

import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class GAJobModel {
    public static final int JOB_TYPE_ITEM = 1001;
    public static final int JOB_TYPE_PRODUCT_ITEM = 1003;
    public static final int JOB_TYPE_VIEW_ITEM = 1002;
    private Item data;
    private int position;
    private CJRGridProduct productData;
    private int type = 1003;
    private View viewData;

    public GAJobModel(Item item, int i10) {
        this.data = item;
        this.position = i10;
    }

    public Item getData() {
        return this.data;
    }

    public int getPosition() {
        return this.position;
    }

    public CJRGridProduct getProductData() {
        return this.productData;
    }

    public int getType() {
        return this.type;
    }

    public View getViewData() {
        return this.viewData;
    }

    public void setData(Item item) {
        this.data = item;
    }

    public void setPosition(int i10) {
        this.position = i10;
    }

    public void setType(int i10) {
        this.type = i10;
    }

    public void setViewData(View view) {
        this.viewData = view;
    }

    public GAJobModel(CJRGridProduct cJRGridProduct, int i10) {
        this.productData = cJRGridProduct;
        this.position = i10;
    }

    public GAJobModel(View view, int i10) {
        this.viewData = view;
        this.position = i10;
    }
}
