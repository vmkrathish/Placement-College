{\rtf1\ansi\ansicpg1252\cocoartf2870
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fmodern\fcharset0 Courier;}
{\colortbl;\red255\green255\blue255;\red56\green62\blue75;\red22\green25\blue36;\red205\green214\blue230;
\red111\green213\blue190;\red159\green215\blue85;\red185\green122\blue229;\red112\green150\blue255;\red167\green197\blue152;
}
{\*\expandedcolortbl;;\cssrgb\c28235\c30980\c36471;\cssrgb\c10980\c12941\c18824;\cssrgb\c83922\c87059\c92157;
\cssrgb\c49804\c85882\c79216;\cssrgb\c67843\c85882\c40392;\cssrgb\c78039\c57255\c91765;\cssrgb\c50980\c66667\c100000;\cssrgb\c70980\c80784\c65882;
}
\paperw11900\paperh16840\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\deftab720
\pard\pardeftab720\partightenfactor0

\f0\fs26 \cf2 \cb3 \expnd0\expndtw0\kerning0
\outl0\strokewidth0 \strokec2 // Online C compiler (editor)\cf4 \strokec4 \
\cf2 \strokec2 // Write and run C online using this editor.\cf4 \strokec4 \
\
\pard\pardeftab720\partightenfactor0
\cf5 \strokec5 #include\cf4 \strokec4  \cf6 \strokec6 <stdio.h>\cf4 \strokec4 \
\
\pard\pardeftab720\partightenfactor0
\cf7 \strokec7 int\cf4 \strokec4  \cf8 \strokec8 main\cf4 \strokec4 () \{\
    \
    \cf7 \strokec7 int\cf4 \strokec4  a[\cf9 \strokec9 3\cf4 \strokec4 ][\cf9 \strokec9 3\cf4 \strokec4 ] = \{\
        \{\cf9 \strokec9 1\cf4 \strokec4 , \cf9 \strokec9 2\cf4 \strokec4 , \cf9 \strokec9 3\cf4 \strokec4 \},\
        \{\cf9 \strokec9 4\cf4 \strokec4 , \cf9 \strokec9 5\cf4 \strokec4 , \cf9 \strokec9 6\cf4 \strokec4 \},\
        \{\cf9 \strokec9 7\cf4 \strokec4 , \cf9 \strokec9 8\cf4 \strokec4 , \cf9 \strokec9 9\cf4 \strokec4 \}\
    \};\
\
    \cf7 \strokec7 int\cf4 \strokec4  i;\
    \cf7 \strokec7 int\cf4 \strokec4  top=\cf9 \strokec9 0\cf4 \strokec4 , bottom=n\cf5 \strokec5 -\cf9 \strokec9 1\cf4 \strokec4 , left=\cf9 \strokec9 0\cf4 \strokec4 , right=n\cf5 \strokec5 -\cf9 \strokec9 1\cf4 \strokec4 ;\
\
    \cf7 \strokec7 while\cf4 \strokec4  ((left \cf5 \strokec5 <=\cf4 \strokec4  right) \cf5 \strokec5 &&\cf4 \strokec4  (top \cf5 \strokec5 <=\cf4 \strokec4  bottom))\{\
\
        \cf7 \strokec7 for\cf4 \strokec4 (i = left; i\cf5 \strokec5 <=\cf4 \strokec4 right; i\cf5 \strokec5 ++\cf4 \strokec4 )\{\
            \cf8 \strokec8 printf\cf4 \strokec4 (\cf6 \strokec6 "%d "\cf4 \strokec4 , a[top][i]);\
        \}\
        top\cf5 \strokec5 ++\cf4 \strokec4 ;\
\
        \cf7 \strokec7 for\cf4 \strokec4 (i=top; i\cf5 \strokec5 <=\cf4 \strokec4 bottom; i\cf5 \strokec5 ++\cf4 \strokec4 )\{\
            \cf8 \strokec8 printf\cf4 \strokec4 (\cf6 \strokec6 "%d "\cf4 \strokec4 , a[i][right]);\
        \}\
        right\cf5 \strokec5 --\cf4 \strokec4 ;\
\
        \cf7 \strokec7 if\cf4 \strokec4  (left\cf5 \strokec5 <=\cf4 \strokec4 right)\{\
            \cf7 \strokec7 for\cf4 \strokec4 (i=left; i\cf5 \strokec5 >=\cf4 \strokec4 right; i\cf5 \strokec5 --\cf4 \strokec4 )\{\
                \cf8 \strokec8 printf\cf4 \strokec4 (\cf6 \strokec6 "%d "\cf4 \strokec4 , a[bottom][i]);\
            \}\
            bottom\cf5 \strokec5 --\cf4 \strokec4 ;\
        \}\
        \cf7 \strokec7 if\cf4 \strokec4  (top\cf5 \strokec5 <=\cf4 \strokec4 bottom)\{\
            \cf7 \strokec7 for\cf4 \strokec4 (i=top; i\cf5 \strokec5 >=\cf4 \strokec4 bottom; i\cf5 \strokec5 --\cf4 \strokec4 )\{\
                \cf8 \strokec8 printf\cf4 \strokec4 (\cf6 \strokec6 "%d "\cf4 \strokec4 , a[i][left]);\
            \}\
            left\cf5 \strokec5 ++\cf4 \strokec4 ;\
        \}\
    \}\
    \cf7 \strokec7 return\cf4 \strokec4  \cf9 \strokec9 0\cf4 \strokec4 ;\
\}\
}