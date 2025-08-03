package com.example.cc_pharmacie;

import java.util.List;

public class Matrix {

    private final String matrixName ;
    private List<List<Integer>>  ledStates;

    public Matrix(String matrixName) {
        this.matrixName = matrixName;
    }

    public String getMatrixName() {
        return matrixName;
    }

    public List<List<Integer>> getLedStates() {
        return ledStates;
    }

    public void setLedStates(List<List<Integer>> ledStates) {
        this.ledStates = ledStates;
    }
}