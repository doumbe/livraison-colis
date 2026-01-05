package com.hibernatelearn.tutorial.domain;

public enum Certification {

    TOUS_PUBLIC(      1,"Tous public"),
    INTERDIT_MOINS_12(2, "Interdit aux moins de 12"),
    INTERDIT_MOINS_16(3, "Interdit aux moins de 16"),
    INTERDIT_MOINS_18(4, "Interdit aux moins de 18");

    private Integer key;
    private String description;

    private Certification(Integer  key, String description) {
        this.key = key;
        this.description = description;
    }

    public Integer getKey() {
        return key;
    }
    public void setKey(Integer key) {
        this.key = key;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }


}
