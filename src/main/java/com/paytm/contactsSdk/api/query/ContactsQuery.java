package com.paytm.contactsSdk.api.query;

import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.paytm.contactsSdk.api.ContactsProviderHelper;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.models.Contact;
import com.paytm.contactsSdk.utils.ContactUtil;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;
import pg42gf77.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001:\u0001EBe\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0017j\b\u0012\u0004\u0012\u00020\u0001`\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0017j\b\u0012\u0004\u0012\u00020\u0001`\u00182\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010!J/\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00012\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0017j\b\u0012\u0004\u0012\u00020\u0001`\u0018H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b)\u0010(J\u0011\u0010,\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b+\u0010(J\u0011\u0010.\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b-\u0010(J%\u00102\u001a\u0002012\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b2\u00103R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00104\u001a\u0004\b7\u00106R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00108\u001a\u0004\b9\u0010(R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010=\u001a\u0004\b\n\u0010!R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010>\u001a\u0004\b?\u0010@R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\r\u0010A\u001a\u0004\b\r\u0010BR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010A\u001a\u0004\bC\u0010BR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010A\u001a\u0004\bD\u0010B¨\u0006F"}, d2 = {"Lcom/paytm/contactsSdk/api/query/ContactsQuery;", "", "", "offset", CJRConstants.PAGE_SIZE, "", "searchKey", "", "keywordSearch", "", "isIndianMobOnly", "Lcom/paytm/contactsSdk/api/query/EnrichmentQuery;", "enrichmentQuery", "isFavourites", "hasProfilePic", "hasWhatsapp", "<init>", "(IILjava/lang/String;Ljava/util/List;ZLcom/paytm/contactsSdk/api/query/EnrichmentQuery;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Ljava/lang/StringBuilder;", "queryString", "", "appendSortBy", "(Ljava/lang/StringBuilder;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "args", "appendPaginationIfExist", "(Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V", "placeHolderValueArray", "verticalName", "appendConditionQueryIfExist", "(Ljava/lang/StringBuilder;Ljava/util/ArrayList;Ljava/lang/String;)V", "isEnrichmentHasCondition", "()Z", "value", "getPlaceHolderForValueAndAddValueInArray", "(Ljava/lang/Object;Ljava/util/ArrayList;)Ljava/lang/String;", "isPhoneNumber", "(Ljava/lang/String;)Z", "toString", "()Ljava/lang/String;", "getFavouriteCondition$contacts_sdk_release", "getFavouriteCondition", "getHasProfilePicCondition$contacts_sdk_release", "getHasProfilePicCondition", "getHasWhatsappCondition$contacts_sdk_release", "getHasWhatsappCondition", "isSortBy", "grouping", "Lpg42gf77/MY3jR;", "getQuery", "(ZZLjava/lang/String;)Lpg42gf77/MY3jR;", "I", "getOffset", "()I", "getPageSize", "Ljava/lang/String;", "getSearchKey", "Ljava/util/List;", "getKeywordSearch", "()Ljava/util/List;", "Z", "Lcom/paytm/contactsSdk/api/query/EnrichmentQuery;", "getEnrichmentQuery", "()Lcom/paytm/contactsSdk/api/query/EnrichmentQuery;", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getHasProfilePic", "getHasWhatsapp", "Builder", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactsQuery {
    private final EnrichmentQuery enrichmentQuery;
    private final Boolean hasProfilePic;
    private final Boolean hasWhatsapp;
    private final Boolean isFavourites;
    private final boolean isIndianMobOnly;
    private final List<String> keywordSearch;
    private final int offset;
    private final int pageSize;
    private final String searchKey;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0015\u0010\u0005\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0015J\u0015\u0010\b\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0015J\u0015\u0010\t\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0006J\u0014\u0010\u0017\u001a\u00020\u00002\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\rR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u0012\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u0012\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/paytm/contactsSdk/api/query/ContactsQuery$Builder;", "", "()V", "enrichmentQuery", "Lcom/paytm/contactsSdk/api/query/EnrichmentQuery;", "hasProfilePic", "", "Ljava/lang/Boolean;", "hasWhatsapp", "isFavourites", "isIndianMobOnly", "keywordSearch", "", "", "offset", "", CJRConstants.PAGE_SIZE, "searchKey", "build", "Lcom/paytm/contactsSdk/api/query/ContactsQuery;", "value", "(Ljava/lang/Boolean;)Lcom/paytm/contactsSdk/api/query/ContactsQuery$Builder;", "isIndianMobNumOnly", "keyword", SFMiYa.INTENT_EXTRA_AMENITY_KEY_LIST, "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {
        private EnrichmentQuery enrichmentQuery;
        private Boolean hasProfilePic;
        private Boolean hasWhatsapp;
        private Boolean isFavourites;
        private boolean isIndianMobOnly;
        private int offset;
        private int pageSize;
        private String searchKey = "";
        private List<String> keywordSearch = new ArrayList();

        public final ContactsQuery build() {
            return new ContactsQuery(this.offset, this.pageSize, this.searchKey, this.keywordSearch, this.isIndianMobOnly, this.enrichmentQuery, this.isFavourites, this.hasProfilePic, this.hasWhatsapp, null);
        }

        public final Builder enrichmentQuery(EnrichmentQuery enrichmentQuery) {
            this.enrichmentQuery = enrichmentQuery;
            return this;
        }

        public final Builder hasProfilePic(Boolean value) {
            this.hasProfilePic = value;
            return this;
        }

        public final Builder hasWhatsapp(Boolean value) {
            this.hasWhatsapp = value;
            return this;
        }

        public final Builder isFavourites(Boolean value) {
            this.isFavourites = value;
            return this;
        }

        public final Builder isIndianMobNumOnly(boolean value) {
            this.isIndianMobOnly = value;
            return this;
        }

        public final Builder keyword(List<String> keyList) {
            Intrinsics.checkNotNullParameter(keyList, "keyList");
            this.keywordSearch = keyList;
            return this;
        }

        public final Builder offset(int offset) {
            this.offset = offset;
            return this;
        }

        public final Builder pageSize(int pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        public final Builder searchKey(String searchKey) {
            Intrinsics.checkNotNullParameter(searchKey, "searchKey");
            this.searchKey = searchKey;
            return this;
        }
    }

    public /* synthetic */ ContactsQuery(int i10, int i11, String str, List list, boolean z10, EnrichmentQuery enrichmentQuery, Boolean bool, Boolean bool2, Boolean bool3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, str, list, z10, enrichmentQuery, bool, bool2, bool3);
    }

    private final void appendConditionQueryIfExist(StringBuilder queryString, ArrayList<Object> placeHolderValueArray, String verticalName) {
        if (isEnrichmentHasCondition() || this.searchKey.length() > 0 || this.isIndianMobOnly || !this.keywordSearch.isEmpty()) {
            queryString.append(" HAVING ");
        }
        if (this.isIndianMobOnly) {
            queryString.append("contacts_phones.sanitisedNumber NOT IN (" + getPlaceHolderForValueAndAddValueInArray("-1", placeHolderValueArray) + ")");
        }
        if (isEnrichmentHasCondition()) {
            if (this.isIndianMobOnly) {
                queryString.append(" AND ");
            }
            EnrichmentQuery enrichmentQuery = this.enrichmentQuery;
            String strNotQuery$contacts_sdk_release = enrichmentQuery != null ? enrichmentQuery.notQuery$contacts_sdk_release(placeHolderValueArray) : null;
            EnrichmentQuery enrichmentQuery2 = this.enrichmentQuery;
            String strAndQuery$contacts_sdk_release = enrichmentQuery2 != null ? enrichmentQuery2.andQuery$contacts_sdk_release(placeHolderValueArray) : null;
            EnrichmentQuery enrichmentQuery3 = this.enrichmentQuery;
            queryString.append("( " + strNotQuery$contacts_sdk_release + " AND ( " + strAndQuery$contacts_sdk_release + " OR " + (enrichmentQuery3 != null ? enrichmentQuery3.orQuery$contacts_sdk_release(placeHolderValueArray) : null) + " ))");
        }
        if (!this.keywordSearch.isEmpty()) {
            if (this.isIndianMobOnly || isEnrichmentHasCondition()) {
                queryString.append(" AND ");
            }
            queryString.append("(");
            int size = this.keywordSearch.size();
            for (int i10 = 0; i10 < size; i10++) {
                queryString.append("(contacts.name Like '%'||" + getPlaceHolderForValueAndAddValueInArray(this.keywordSearch.get(i10), placeHolderValueArray) + "||'%')");
                if (i10 != this.keywordSearch.size() - 1) {
                    queryString.append(" OR ");
                }
            }
            queryString.append(")");
        }
        if (this.searchKey.length() > 0) {
            if (this.isIndianMobOnly || isEnrichmentHasCondition() || !this.keywordSearch.isEmpty()) {
                queryString.append(" AND ");
            }
            queryString.append("(contacts.name Like '%'||" + getPlaceHolderForValueAndAddValueInArray(this.searchKey, placeHolderValueArray) + "||'%'");
            if (isPhoneNumber(this.searchKey)) {
                queryString.append(" OR ");
                queryString.append("REPLACE(REPLACE(REPLACE(contacts_phones.PHONE, ')', ''),'(',''),'-','') Like '%'||" + getPlaceHolderForValueAndAddValueInArray(this.searchKey, placeHolderValueArray) + "||'%')");
            } else {
                queryString.append(")");
            }
            ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(verticalName, "Search key with value " + this.searchKey + " passed from " + verticalName, ContactsConstant.SEARCH_KEY_CALLED, null, null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
        }
    }

    private final void appendPaginationIfExist(StringBuilder queryString, ArrayList<Object> args) {
        int i10 = this.pageSize;
        if (i10 > 0) {
            queryString.append(" LIMIT " + getPlaceHolderForValueAndAddValueInArray(Integer.valueOf(this.offset * i10), args) + "," + getPlaceHolderForValueAndAddValueInArray(Integer.valueOf(this.pageSize), args));
        }
    }

    private final void appendSortBy(StringBuilder queryString) {
        queryString.append(" order by CASE WHEN contacts.name REGEXP '^[A-Za-z].*' THEN 1 ELSE 2 END , contacts.name COLLATE NOCASE ASC");
    }

    private final String getPlaceHolderForValueAndAddValueInArray(Object value, ArrayList<Object> args) {
        args.add(value);
        return "?";
    }

    private final boolean isEnrichmentHasCondition() {
        EnrichmentQuery enrichmentQuery = this.enrichmentQuery;
        return enrichmentQuery != null && enrichmentQuery.getIsConditionalQuery();
    }

    private final boolean isPhoneNumber(String searchKey) {
        return Pattern.compile("^[0-9 -,;)(/+*#.N]+$").matcher(searchKey).matches();
    }

    public final EnrichmentQuery getEnrichmentQuery() {
        return this.enrichmentQuery;
    }

    public final String getFavouriteCondition$contacts_sdk_release() {
        Boolean bool = this.isFavourites;
        if (bool == null) {
            return null;
        }
        return "contacts.starred = " + (bool.booleanValue() ? 1 : 0);
    }

    public final Boolean getHasProfilePic() {
        return this.hasProfilePic;
    }

    public final String getHasProfilePicCondition$contacts_sdk_release() {
        Boolean bool = this.hasProfilePic;
        if (bool != null) {
            return bool.booleanValue() ? "contacts.photoUri IS NOT NULL" : "contacts.photoUri IS NULL";
        }
        return null;
    }

    public final Boolean getHasWhatsapp() {
        return this.hasWhatsapp;
    }

    public final String getHasWhatsappCondition$contacts_sdk_release() {
        Boolean bool = this.hasWhatsapp;
        if (bool == null) {
            return null;
        }
        return "contacts_phones.hasWhatsapp = " + (bool.booleanValue() ? 1 : 0);
    }

    public final List<String> getKeywordSearch() {
        return this.keywordSearch;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final MY3jR getQuery(boolean isSortBy, boolean grouping, String verticalName) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        ArrayList<Object> arrayList = new ArrayList<>();
        StringBuilder sb2 = new StringBuilder();
        if (!grouping || ContactsProviderHelper.INSTANCE.isFirstSync$contacts_sdk_release()) {
            sb2.append("SELECT contacts.name,");
        } else {
            sb2.append("SELECT GROUP_CONCAT(DISTINCT (contacts.name)) AS name,");
        }
        sb2.append("contacts.id,contacts.photoUri,contacts.starred,contacts.initials,contacts.nameBgColor,contacts_phones.phone,contacts_phones.sanitisedNumber,contacts_phones.hasWhatsapp,enrichment_data.featureJson FROM (contacts INNER JOIN contacts_phones ON contacts_phones.contact_id = contacts.id )");
        if (this.enrichmentQuery == null) {
            sb2.append("LEFT JOIN enrichment_data ON enrichment_data.phoneNumber = contacts_phones.phone");
        } else {
            sb2.append("INNER JOIN enrichment_data ON enrichment_data.phoneNumber = contacts_phones.phone");
        }
        Objects.toString(this.enrichmentQuery);
        sb2.append(" WHERE ");
        sb2.append("contacts.syncType != " + Contact.SyncType.SYNC_DELETE.ordinal());
        String favouriteCondition$contacts_sdk_release = getFavouriteCondition$contacts_sdk_release();
        String hasProfilePicCondition$contacts_sdk_release = getHasProfilePicCondition$contacts_sdk_release();
        String hasWhatsappCondition$contacts_sdk_release = getHasWhatsappCondition$contacts_sdk_release();
        if (favouriteCondition$contacts_sdk_release != null) {
            sb2.append(" AND " + favouriteCondition$contacts_sdk_release);
        }
        if (hasWhatsappCondition$contacts_sdk_release != null) {
            sb2.append(" AND " + hasWhatsappCondition$contacts_sdk_release);
        }
        if (hasProfilePicCondition$contacts_sdk_release != null) {
            sb2.append(" AND " + hasProfilePicCondition$contacts_sdk_release);
        }
        sb2.append(" GROUP BY contacts_phones.sanitisedNumber");
        appendConditionQueryIfExist(sb2, arrayList, verticalName);
        if (isSortBy) {
            appendSortBy(sb2);
        }
        appendPaginationIfExist(sb2, arrayList);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        MY3jR mY3jR = new MY3jR(string, arrayList.toArray());
        mY3jR.ivfTYNl();
        return mY3jR;
    }

    public final String getSearchKey() {
        return this.searchKey;
    }

    /* JADX INFO: renamed from: isFavourites, reason: from getter */
    public final Boolean getIsFavourites() {
        return this.isFavourites;
    }

    /* JADX INFO: renamed from: isIndianMobOnly, reason: from getter */
    public final boolean getIsIndianMobOnly() {
        return this.isIndianMobOnly;
    }

    private ContactsQuery(int i10, int i11, String str, List<String> list, boolean z10, EnrichmentQuery enrichmentQuery, Boolean bool, Boolean bool2, Boolean bool3) {
        this.offset = i10;
        this.pageSize = i11;
        this.searchKey = str;
        this.keywordSearch = list;
        this.isIndianMobOnly = z10;
        this.enrichmentQuery = enrichmentQuery;
        this.isFavourites = bool;
        this.hasProfilePic = bool2;
        this.hasWhatsapp = bool3;
    }

    public String toString() {
        return "ContactsQuery(offset=" + this.offset + ", pageSize=" + this.pageSize + DxFIWmn.QKbQY + this.searchKey + ", keywordSearch=" + this.keywordSearch + ", isIndianMobOnly=" + this.isIndianMobOnly + ", enrichmentQuery=" + this.enrichmentQuery + ", isFavourites=" + this.isFavourites + ", hasProfilePic=" + this.hasProfilePic + ", hasWhatsapp=" + this.hasWhatsapp + ")";
    }

    public /* synthetic */ ContactsQuery(int i10, int i11, String str, List list, boolean z10, EnrichmentQuery enrichmentQuery, Boolean bool, Boolean bool2, Boolean bool3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, str, list, z10, enrichmentQuery, (i12 & 64) != 0 ? null : bool, (i12 & 128) != 0 ? null : bool2, (i12 & 256) != 0 ? null : bool3);
    }
}
