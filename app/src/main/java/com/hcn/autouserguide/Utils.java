package com.hcn.autouserguide;

import java.io.File;
import java.util.Locale;

public class Utils {

    public static File getApdFile(Locale locale) {
        String language = locale.getLanguage();
        String country = locale.getCountry();

        StringBuilder filePath = new StringBuilder("/apd/");
        filePath.append("Manual").append("_").append(language);
        if (country != null && !"".equals(country)) {
            filePath.append("_").append(country);
        }
        filePath.append(".pdf");
        File pdf=new File(filePath.toString());
        if(!pdf.exists()) {
            pdf=new File("/apd/Manual.pdf");
        }
        return pdf;
    }

    public static File getSystemDataFile(Locale locale) {
        String language = locale.getLanguage();
        String country = locale.getCountry();

        StringBuilder filePath = new StringBuilder("/system/data/");
        filePath.append("Manual").append("_").append(language);
        if (country != null && !"".equals(country)) {
            filePath.append("_").append(country);
        }
        filePath.append(".pdf");
        return new File(filePath.toString());
    }

    // 海外版默认使用英文，国内版默认使用中文
    public static File getDefaultFile() {
        final String apdFileNameOversea = "/apd/Manual_en_US.pdf";
        final String systemDataFileNameOversea = "/system/data/Manual_en_US.pdf";
        final String apdFileName = "/apd/Manual_zh_CN.pdf";
        final String systemDataFileName = "/system/data/Manual_zh_CN.pdf";
        final boolean isOverseaVersion = android.Configures.HConfig.isOverseaVersion();

        File defaultApdFile = new File(isOverseaVersion ? apdFileNameOversea : apdFileName);
        File defaultSystemDataFile = new File(isOverseaVersion ? systemDataFileNameOversea : systemDataFileName);
        if (defaultApdFile.exists()) {
            return defaultApdFile;
        } else {
            return defaultSystemDataFile;
        }
    }
}
