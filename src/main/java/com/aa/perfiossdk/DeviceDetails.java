package com.aa.perfiossdk;

import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class DeviceDetails {
    String brand;
    String manufacturer;
    String model;
    String osVersion;
    String product;
    int sdkVersion;

    public DeviceDetails() {
        this.model = getDeviceModel();
        this.manufacturer = getDeviceManufacturer();
        this.brand = getDeviceBrand();
        this.product = getDeviceProduct();
        this.osVersion = getDeviceOSVersion();
        this.sdkVersion = getDeviceSDKVersion();
        this.model = getDeviceModel();
        this.manufacturer = getDeviceManufacturer();
        this.brand = getDeviceBrand();
        this.product = getDeviceProduct();
        this.osVersion = getDeviceOSVersion();
        this.sdkVersion = getDeviceSDKVersion();
    }

    private static String getDeviceBrand() {
        return Build.BRAND;
    }

    private static String getDeviceManufacturer() {
        return Build.MANUFACTURER;
    }

    private static String getDeviceModel() {
        return Build.MODEL;
    }

    private static String getDeviceOSVersion() {
        return Build.VERSION.RELEASE;
    }

    private static String getDeviceProduct() {
        return Build.PRODUCT;
    }

    private static int getDeviceSDKVersion() {
        return Build.VERSION.SDK_INT;
    }

    public String getErrorMessage(String str, String str2) {
        return "{model:'" + this.model + "', manufacturer:'" + this.manufacturer + "', brand:'" + this.brand + "', product:'" + this.product + "', osVersion:'" + this.osVersion + "', sdkVersion:" + this.sdkVersion + "', errorMessage:" + str + "', stackTrace:" + str2 + '}';
    }

    public String toString() {
        return "DeviceDetails : {model:'" + this.model + "', manufacturer:'" + this.manufacturer + "', brand:'" + this.brand + "', product:'" + this.product + "', osVersion:'" + this.osVersion + "', sdkVersion:" + this.sdkVersion + '}';
    }
}
