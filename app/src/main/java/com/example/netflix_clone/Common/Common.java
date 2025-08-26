package com.example.netflix_clone.Common;

public class Common {

    //NODOS
    public static final String NODO_MOVIES = "Movies";
    public static final String NODO_GENERAL = "General";
    public static final String ELEMENTO_NODO_CATEGORIA = "categoryMovie";
    public static final String CATEGORY_TENDENCIAS = "Tendencias";
    public static final String CATEGORY_ANIMES = "Animes";
    public static final String CATEGORY_VARIADOS = "Variados";
    public static final String CATEGORY_ACCION = "Accion";
    public static final String NODO_MOVIES_TOPTEN = "TopTen";
    public static final String CATEGORY_COMEDIA = "Comedia";
    public static final String MOBILE_NUMBER = "+525547799767";
    public static final String NODO_ESTRENOS = "Estrenos";
    public static final String NODO_MOVIES_CATEGORIES ="Categorias" ;
    public static final String NODO_SERIES = "Series";
    public static final String NODO_TEMPORADAS = "Temporadas";
    public static final String NODO_CAPITULOS = "Capitulos";
    public static final String NODO_USUARIOS = "Usuarios";

    private static String categorySelect="";

    public static String getCategorySelected() {
        return categorySelect;
    }
    public static void setCategorySelect(String categorySelect){
        Common.categorySelect=categorySelect;
    }
}