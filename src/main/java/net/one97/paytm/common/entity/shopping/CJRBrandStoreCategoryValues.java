package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRBrandStoreCategoryValues implements IJRDataModel {

    @SerializedName("count")
    private String mCategoryCount;

    @SerializedName("id")
    private String mCategoryId;

    @SerializedName("name")
    private String mCategoryName;

    @SerializedName("mIsCategoryAndIsLeaf")
    private boolean mIsCategoryAndIsLeaf;

    @SerializedName("mIsClicked")
    private boolean mIsClicked;

    @SerializedName("mIsDeleted")
    private boolean mIsDeleted;

    @SerializedName("mIsExpanded")
    private boolean mIsExpanded;

    @SerializedName("mIsLastLeafNode")
    private boolean mIsLastLeafNode;

    @SerializedName("mIsLastSelected")
    private boolean mIsLastSelected;

    @SerializedName("mIsLeafNode")
    private boolean mIsLeafNode;

    @SerializedName("mIsMainCategory")
    private boolean mIsMainCategory;

    @SerializedName("mIsSubCategory")
    private boolean mIsSubCategory;

    @SerializedName("mLevel")
    private int mLevel;

    @SerializedName("mParent")
    private CJRBrandStoreCategoryValues mParent;

    @SerializedName("cats")
    private ArrayList<CJRBrandStoreCategoryValues> mValues;

    public String getCategoryCount() {
        return this.mCategoryCount;
    }

    public String getCategoryId() {
        return this.mCategoryId;
    }

    public String getCategoryName() {
        return this.mCategoryName;
    }

    public int getLevel() {
        return this.mLevel;
    }

    public CJRBrandStoreCategoryValues getParent() {
        return this.mParent;
    }

    public ArrayList<CJRBrandStoreCategoryValues> getValues() {
        return this.mValues;
    }

    public boolean isCategoryAndIsLeaf() {
        return this.mIsCategoryAndIsLeaf;
    }

    public boolean isClicked() {
        return this.mIsClicked;
    }

    public boolean isDeleted() {
        return this.mIsDeleted;
    }

    public boolean isExpanded() {
        return this.mIsExpanded;
    }

    public boolean isLastLeafNode() {
        return this.mIsLastLeafNode;
    }

    public boolean isLastSelected() {
        return this.mIsLastSelected;
    }

    public boolean isLeafNode() {
        return this.mIsLeafNode;
    }

    public boolean isMainCategory() {
        return this.mIsMainCategory;
    }

    public boolean isSubCategory() {
        return this.mIsSubCategory;
    }

    public void setCategoryCount(String str) {
        this.mCategoryCount = str;
    }

    public void setCategoryId(String str) {
        this.mCategoryId = str;
    }

    public void setCategoryName(String str) {
        this.mCategoryName = str;
    }

    public void setIsCategoryAndIsLeaf(boolean z10) {
        this.mIsCategoryAndIsLeaf = z10;
    }

    public void setIsClicked(boolean z10) {
        this.mIsClicked = z10;
    }

    public void setIsDeleted(boolean z10) {
        this.mIsDeleted = z10;
    }

    public void setIsExpanded(boolean z10) {
        this.mIsExpanded = z10;
    }

    public void setIsLastLeafNode(boolean z10) {
        this.mIsLastLeafNode = z10;
    }

    public void setIsLastSelected(boolean z10) {
        this.mIsLastSelected = z10;
    }

    public void setIsLeafNode(boolean z10) {
        this.mIsLeafNode = z10;
    }

    public void setIsMainCategory(boolean z10) {
        this.mIsMainCategory = z10;
    }

    public void setIsSubCategory(boolean z10) {
        this.mIsSubCategory = z10;
    }

    public void setLevel(int i10) {
        this.mLevel = i10;
    }

    public void setParent(CJRBrandStoreCategoryValues cJRBrandStoreCategoryValues) {
        this.mParent = cJRBrandStoreCategoryValues;
    }

    public void setValues(ArrayList<CJRBrandStoreCategoryValues> arrayList) {
        this.mValues = arrayList;
    }
}
