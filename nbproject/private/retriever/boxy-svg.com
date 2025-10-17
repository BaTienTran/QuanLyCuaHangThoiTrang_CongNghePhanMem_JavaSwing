<!DOCTYPE html>
<html>
  <head>
    <base href="/"/>
    <meta charset="UTF-8">

    <!-- Security settings -->
    <meta http-equiv="Content-Security-Policy" content="
      default-src
       'self';
      script-src
       'self'
        blob:
        https://apis.google.com
        https://*.paddle.com
        https://www.youtube.com
        https://s.ytimg.com;
      child-src
       'self'
        blob:
        https://www.youtube-nocookie.com
        https://*.paddle.com;
      frame-src
       'self'
        blob:
        https://boxy-svg.com/__/auth/iframe
        https://www.youtube-nocookie.com
        https://*.paddle.com;
      object-src
        'none';
      font-src
       'self'
        blob:
        data:
        https://fonts.gstatic.com;
      style-src
       'self'
       'unsafe-inline'
        https://*.paddle.com
        https://fonts.googleapis.com;
      img-src
       'self'
        data:
        blob:
        https://boxy-svg.com
        https://storage.boxy-svg.com
        https://*.paddle.com
        https://i.ytimg.com
        https://img.youtube.com;
      media-src
        'none';
      connect-src
       'self'
        data:
        blob:
        https://boxy-svg.com
        https://storage.boxy-svg.com
        https://*.googleapis.com
        https://*.cloudfunctions.net
        https://fonts.gstatic.com
        https://paddle.com
        https://*.paddle.com
        https://*.a1.typesense.net;
    ">

    <title>Boxy SVG Editor</title>
    <meta name="description" content="Create and edit Scalable Vector Graphics (SVG) files online">

    <!-- Viewport settings -->
    <meta name="viewport" content="width=device-width, initial-scale=1.0, user-scalable=no">

    <!-- Xel settings -->
    <meta name="xel-theme">
    <meta name="xel-icons" content="/icons/default.svg">
    <meta name="xel-locales" content="/locales/en.ftl">
    <meta name="xel-accent-color">

    <!-- Favicons -->
    <link rel="icon" type="image/png" sizes="128x128" href="/icons/app/128.png">
    <link rel="icon" type="image/png" sizes="16x16" href="/icons/app/16.png">
    <link rel="icon" type="image/png" sizes="32x32" href="/icons/app/32.png">

    <!-- Paddle -->
    <script src="https://cdn.paddle.com/paddle/paddle.js"></script>

    <!-- YouTube -->
    <script src="https://www.youtube.com/iframe_api"></script>

    <!-- App -->
    <script src="/fallback.js"></script>
    <script src="/portal-app.js" type="module"></script>
  </head>

  <body id="body" data-app="portal" data-system="">
    <bx-portalapp id="app"></bx-portalapp>
  </body>
</html>