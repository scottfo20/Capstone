package com.ronda.cajamarca;

public class Constants {

    // Nombres de las colecciones en Firestore.
    public static final String COLLECTION_USERS = "users";
    public static final String COLLECTION_REPORTS = "reports";

    // Campos del documento de usuario.
    public static final String USER_ID = "userId";
    public static final String USER_PHONE = "phoneNumber";
    public static final String USER_SECTOR = "sector";
    public static final String USER_PHOTO_URL = "photoUrl";

    // Campos del documento de reporte.
    public static final String REPORT_ID = "reportId";
    public static final String REPORT_TITLE = "title";
    public static final String REPORT_DESCRIPTION = "description";
    public static final String REPORT_LATITUDE = "latitude";
    public static final String REPORT_LONGITUDE = "longitude";
    public static final String REPORT_PHOTOS_URLS = "photosUrls";
    public static final String REPORT_CREATED_AT = "createdAt";
    public static final String REPORT_USER_ID = "userId";
    public static final String REPORT_STATUS = "status";

    // Nombres de los nodos de almacenamiento en Firebase Storage.
    public static final String STORAGE_REPORT_IMAGES = "report_images";

    // Códigos para las peticiones de permisos y otras actividades
    public static final int LOCATION_PERMISSION_REQUEST_CODE = 101;
    public static final int CAMERA_PERMISSION_REQUEST_CODE = 102;
    public static final int IMAGE_PICK_REQUEST_CODE = 103;

    // Distancia para las alertas de ronderos (en metros)
    public static final double RONDERO_ALERT_RADIUS = 2000.0; // 2 km
}