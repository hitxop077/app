package org.npci.upi.security.pinactivitycomponent;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.helpers.DefaultHandler;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o0000OO0 extends DefaultHandler {
    public o0000O0O OooO0OO = null;
    public o00O0000 OooO0Oo = null;
    public String OooO0o0 = null;
    public String OooO0o = null;
    public o000OO OooO0oO = null;
    public o0O0ooO OooO0oo = null;
    public List OooO00o = new ArrayList();
    public List OooO0O0 = new ArrayList();

    public o0000OO0(String str) throws o00O0O {
        try {
            SAXParserFactory.newInstance().newSAXParser().parse(new InputSource(new StringReader(str)), this);
        } catch (Exception unused) {
            throw new o00O0O(o00Oo0.PARSER_MIS_CONFIG);
        }
    }

    public String OooO00o() {
        return this.OooO0oO.OooO00o();
    }

    public List OooO0O0() {
        return this.OooO00o;
    }

    public List OooO0OO() {
        return this.OooO0O0;
    }

    public String OooO0Oo() {
        return this.OooO0oo.OooO00o();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i10, int i11) {
        this.OooO0o0 += String.copyValueOf(cArr, i10, i11).trim();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) {
        str3.getClass();
        switch (str3) {
            case "keyListSignature":
                this.OooO0oO.OooO0OO(this.OooO0o);
                this.OooO0o = "";
                break;
            case "signatureValue":
                this.OooO0o = this.OooO0o0;
                break;
            case "key":
                this.OooO00o.add(this.OooO0OO);
                break;
            case "param":
                this.OooO0O0.add(this.OooO0Oo);
                break;
            case "paramValue":
                this.OooO0Oo.OooO0OO(this.OooO0o0);
                break;
            case "keyValue":
                this.OooO0OO.OooO0O0(this.OooO0o0);
                break;
            case "paramListSignature":
                this.OooO0oo.OooO0OO(this.OooO0o);
                this.OooO0o = "";
                break;
        }
        this.OooO0o0 = "";
    }

    public void finalize() {
        o000Oo0.OooO0O0("KeyParser Destroyed");
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) {
        str3.getClass();
        switch (str3) {
            case "keyListSignature":
                o000OO o000oo = new o000OO();
                this.OooO0oO = o000oo;
                o000oo.OooO00o(attributes.getValue("code"));
                this.OooO0oO.OooO0O0(attributes.getValue("owner"));
                this.OooO0oO.OooO0Oo(attributes.getValue("type"));
                break;
            case "key":
                o0000O0O o0000o0o = new o0000O0O();
                this.OooO0OO = o0000o0o;
                o0000o0o.OooO0OO(attributes.getValue("ki"));
                this.OooO0OO.OooO00o(attributes.getValue("code"));
                break;
            case "param":
                o00O0000 o00o0000 = new o00O0000();
                this.OooO0Oo = o00o0000;
                o00o0000.OooO00o(attributes.getValue("code"));
                this.OooO0Oo.OooO0O0(attributes.getValue("owner"));
                break;
            case "paramListSignature":
                o0O0ooO o0o0ooo = new o0O0ooO();
                this.OooO0oo = o0o0ooo;
                o0o0ooo.OooO00o(attributes.getValue("code"));
                this.OooO0oo.OooO0O0(attributes.getValue("owner"));
                this.OooO0oo.OooO0Oo(attributes.getValue("type"));
                break;
        }
        this.OooO0o0 = "";
    }
}
