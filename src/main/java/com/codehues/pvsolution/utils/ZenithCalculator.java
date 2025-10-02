package com.codehues.pvsolution.utils;

public class ZenithCalculator {
	/**
     * Calculates the solar zenith angle in degrees.
     * Formula: cos(z) = (GHI - DHI) / DNI
     *
     * @param GHI Global Horizontal Irradiance (W/m²)
     * @param DHI Diffuse Horizontal Irradiance (W/m²)
     * @param DNI Direct Normal Irradiance (W/m²)
     * @return Zenith angle in degrees, or NaN if invalid.
     */
    public static double calculateZenith(double GHI, double DHI, double DNI) {
        // Avoid division by zero or negative DNI
        if (DNI <= 0) {
            return Double.NaN; // invalid calculation
        }

        // Compute ratio
        double ratio = (GHI - DHI) / DNI;

        // Clip to [-1, 1] to handle rounding/measurement errors
        if (ratio > 1.0) ratio = 1.0;
        if (ratio < -1.0) ratio = -1.0;

        // Compute zenith in radians
        double zRad = Math.acos(ratio);

        // Convert to degrees
        return Math.toDegrees(zRad);
    }
}
