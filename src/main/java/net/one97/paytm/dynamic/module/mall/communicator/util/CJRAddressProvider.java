package net.one97.paytm.dynamic.module.mall.communicator.util;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.HashMap;
import net.one97.paytm.common.entity.shopping.CJRAddress;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRAddressProvider {
    public static HashMap<String, Object> getAddressDataFromCacheJson(Context context) {
        HashMap<String, Object> map = new HashMap<>();
        if (!TextUtils.isEmpty(getAddressId(context))) {
            map.put("id", getAddressId(context));
            map.put("name", getUserName(context));
            map.put("city", getCityName(context));
            map.put("state", getState(context));
            map.put(SFMiYa.KEY_PIN, getPincode(context));
            map.put("mobile", getMobile(context));
            map.put(SFMiYa.KEY_ADDRESS_1, getAddressLine1(context));
            map.put(SFMiYa.KEY_ADDRESS_2, getAddressLine2(context));
            map.put("areaType", getAreaType(context));
            map.put("type", getType(context));
            map.put("areaName", getAreaName(context));
            HashMap map2 = new HashMap();
            map2.put("longitude", getLongitude(context));
            map2.put("latitude", getLatitude(context));
            map.put("location", map2);
        }
        return map;
    }

    private static String getAddressId(Context context) {
        CJRAddress savedAddress = getSavedAddress(context);
        return savedAddress == null ? "" : savedAddress.getId();
    }

    private static String getAddressLine1(Context context) {
        CJRAddress savedAddress = getSavedAddress(context);
        return savedAddress == null ? "" : savedAddress.getAddress1();
    }

    private static String getAddressLine2(Context context) {
        CJRAddress savedAddress = getSavedAddress(context);
        return savedAddress == null ? "" : savedAddress.getAddress2();
    }

    public static String getAreaName(Context context) {
        CJRAddress savedAddress = getSavedAddress(context);
        return savedAddress == null ? "" : savedAddress.getAreaName();
    }

    public static String getAreaType(Context context) {
        CJRAddress savedAddress = getSavedAddress(context);
        return savedAddress == null ? "" : savedAddress.getAreaType();
    }

    public static String getCityName(Context context) {
        CJRAddress savedAddress = getSavedAddress(context);
        return savedAddress == null ? "" : savedAddress.getCity();
    }

    public static String getCountry(Context context) {
        CJRAddress savedAddress = getSavedAddress(context);
        return savedAddress == null ? "" : savedAddress.getCountry();
    }

    private static String getDefaultAddressPincodeFromPreferences(Context context) {
        return MallSecuredPrefUtil.getPref(context.getApplicationContext()).bsO5Vo("default_address_pincode", "", true);
    }

    public static String getLatitude(Context context) {
        try {
            CJRAddress savedAddress = getSavedAddress(context);
            if (savedAddress != null && savedAddress.getLocation() != null) {
                return String.valueOf(savedAddress.getLocation().getLatitude());
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static String getLongitude(Context context) {
        try {
            CJRAddress savedAddress = getSavedAddress(context);
            if (savedAddress != null && savedAddress.getLocation() != null) {
                return String.valueOf(savedAddress.getLocation().getLongitude());
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static String getMobile(Context context) {
        CJRAddress savedAddress = getSavedAddress(context);
        return savedAddress == null ? "" : savedAddress.getMobile();
    }

    public static String getPincode(Context context) {
        CJRAddress savedAddress = getSavedAddress(context);
        return savedAddress != null ? savedAddress.getPin() : getDefaultAddressPincodeFromPreferences(context);
    }

    private static CJRAddress getSavedAddress(Context context) {
        String strBsO5Vo = MallSecuredPrefUtil.getPref(context.getApplicationContext()).bsO5Vo("SAVE_SELECTED_ADDRESS", "", false);
        if (TextUtils.isEmpty(strBsO5Vo)) {
            return null;
        }
        return (CJRAddress) WeexSerializer.convertToPojo(strBsO5Vo, CJRAddress.class);
    }

    public static String getState(Context context) {
        CJRAddress savedAddress = getSavedAddress(context);
        return savedAddress == null ? "" : savedAddress.getState();
    }

    public static String getType(Context context) {
        CJRAddress savedAddress = getSavedAddress(context);
        return savedAddress == null ? "" : savedAddress.getType();
    }

    public static String getUserName(Context context) {
        CJRAddress savedAddress = getSavedAddress(context);
        return savedAddress == null ? "" : savedAddress.getName();
    }

    public static void removeAddressListAndSavedAddress(Context context) {
        MallSecuredPrefUtil.getPref(context.getApplicationContext()).oZ7qYn("SAVE_SELECTED_ADDRESS_LIST_RESPONSE", false);
        CJRAddress savedAddress = getSavedAddress(context);
        if (savedAddress == null || TextUtils.isEmpty(savedAddress.getAddress1())) {
            return;
        }
        CJRAddress cJRAddress = new CJRAddress();
        cJRAddress.setPin(savedAddress.getPin());
        setSavedAddress(context, cJRAddress);
    }

    public static void setSavedAddress(Context context, CJRAddress cJRAddress) {
        MallSecuredPrefUtil.getPref(context.getApplicationContext()).wtGiK9b("SAVE_SELECTED_ADDRESS", JsonSerializer.toJson(cJRAddress), false);
        aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(new Intent("ACTION_UPDATE_PINCODE"));
    }
}
