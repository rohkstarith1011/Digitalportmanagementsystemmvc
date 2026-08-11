package com.crimsonlogic.model.abstractclasses;

import java.util.Objects;

public abstract class TransportAsset {
    private String assetId;
    private String assetName;


    public TransportAsset() {
    }

    public TransportAsset(String assetId, String assetName ) {
        this.assetId = assetId;
        this.assetName = assetName;
    }

    public String getAssetId() {
        return assetId;
    }

    public void setAssetId(String assetId) {
        this.assetId = assetId;
    }

    public String getAssetName() {
        return assetName;
    }

    public void setAssetName(String assetName) {
        this.assetName = assetName;
    }


    @Override
    public String toString() {
        return "Id = " + assetId +
                "\nName = " + assetName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TransportAsset that = (TransportAsset) o;
        return Objects.equals(assetId, that.assetId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(assetId);
    }
}
