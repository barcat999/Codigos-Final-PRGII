{- Conceptos Haskell -}

-- Transparencia Referencial:
-- Siempre que llames a 'suma 2 3', el resultado será exactamente 5.
-- No hay variables globales ni estados ocultos que cambien este resultado.
suma :: Int -> Int -> Int
suma x y = x + y

{- Tipos Propios: 'type' vs 'data' -}

-- 'type' crea un sinónimo (no crea un tipo nuevo, mejora la legibilidad)
type Radio = Float
type Base  = Float
type Altura = Float

-- 'data' crea un tipo nuevo con múltiples constructores (Tipo Suma)
data Figura = Circulo Radio | Rectangulo Base Altura

area :: Figura -> Float
area (Circulo r)      = pi * r * r
area (Rectangulo b h) = b * h

{- Data y Record Syntax -}

-- 1. Definición con Record Syntax
-- 'deriving (Show, Eq)' permite imprimirlo en GHCi y compararlo con (==)
data Alumno = Alumno {
    legajo   :: Int,
    nombre   :: String,
    promedio :: Float
} deriving (Show, Eq)

-- 2. Instanciación (podés nombrar los campos en cualquier orden)
alumno1 :: Alumno
alumno1 = Alumno { legajo = 1045, nombre = "Alejo", promedio = 8.5 }

-- 3. Uso de los getters automáticos en una función
estaPromocionado :: Alumno -> Bool
estaPromocionado a = promedio a >= 7.0
-- Llamada: estaPromocionado alumno1  ==>  True

-- 4. "Actualización" inmutable (devuelve una COPIA nueva)
subirNota :: Alumno -> Float -> Alumno
subirNota a nuevaNota = a { promedio = nuevaNota }


{- Listas por Comprensión -}

-- [ expresión | generador , condición ]
doblesDePares :: [Int]
doblesDePares = [ x * 2 | x <- [1..10], even x ]
-- Resultado: [4, 8, 12, 16, 20]


{- Evaluación Perezosa -}

-- 1. LISTAS INFINITAS (El ejemplo clásico de examen)
-- [1..] representa todos los naturales al infinito; nunca termina de generarse sola
primerosCincoPares :: [Int]
primerosCincoPares = take 5 [ x | x <- [1..], even x ]
-- Resultado: [2, 4, 6, 8, 10]
-- Haskell solo genera elementos hasta que 'take 5' queda satisfecho y frena.

-- 2. EVITAR CÁLCULOS INNECESARIOS (O errores en argumentos no usados)
ignorarSegundo :: Int -> Int -> Int
ignorarSegundo x y = x + 10
-- ignorarSegundo 5 (div 1 0)   ==>  15
-- No lanza error de división por cero porque 'y' jamás se usa en el cuerpo.


{- Función a Trozos (Guardas) -}

-- Función matemática a trozos (función signo)
signo :: Int -> Int
signo x
    | x < 0     = -1
    | x == 0    = 0
    | otherwise = 1

{- Definiciones Locales: where y let -}

-- 'where' va al final y es visible en todas las guardas de la función
estadoAlumno :: Float -> Float -> String
estadoAlumno n1 n2
    | prom >= 7 = "Promocionado"
    | prom >= 4 = "Regular"
    | otherwise = "Libre"
    where prom = (n1 + n2) / 2

-- 'let ... in' es una expresión en sí misma (se puede usar en cualquier lado)
areaCilindro :: Float -> Float -> Float
areaCilindro r h =
    let areaBase = pi * r ^ 2
        areaLateral = 2 * pi * r * h
    in  2 * areaBase + areaLateral

{- Recursividad y Pattern Matching -}

-- Suma los elementos de una lista
sumarLista :: [Int] -> Int
sumarLista []     = 0                  -- Caso base (Pattern Matching con lista vacía)
sumarLista (x:xs) = x + sumarLista xs  -- Caso recursivo: separa cabeza 'x' y cola 'xs'


{- Expresión Lambda -}

-- Función anónima (\param -> expresión) usada inline dentro de orden superior
transformar :: [Int] -> [Int]
transformar xs = map (\x -> x * 2 + 1) xs
-- transformar [1, 2, 3]  ==>  [3, 5, 7]


{- Currificación, Aplicación Parcial y Secciones -}

-- 1. CURRIFICACIÓN: La firma real es Int -> (Int -> Int)
sumar :: Int -> Int -> Int
sumar x y = x + y

-- 2. APLICACIÓN PARCIAL: Le paso solo 1 argumento en vez de 2
-- Devuelve una función nueva de tipo (Int -> Int) que suma 5 a lo que reciba
sumarCinco :: Int -> Int
sumarCinco = sumar 5
-- sumarCinco 3   ==>  8

-- 3. PARCIALIZACIÓN DE OPERADORES (Secciones) + ORDEN SUPERIOR
-- El operador (*) está currificado; al fijar el 2 obtenemos la función (*2) :: Int -> Int
duplicarTodos :: [Int] -> [Int]
duplicarTodos = map (*2)
-- duplicarTodos [1, 2, 3]  ==>  [2, 4, 6]

-- Secciones:
dividirDiezEntre :: Double -> Double
dividirDiezEntre = (10 /)        -- Sección izquierda: \x -> 10 / x

dividirPorDos :: Double -> Double
dividirPorDos = (/ 2)           -- Sección derecha: \x -> x / 2

mayoresA5 :: [Int] -> [Int]
mayoresA5 = filter (> 5)        -- Equivale a: filter (\x -> x > 5)

agregarCeroAlInicio :: [[Int]] -> [[Int]]
agregarCeroAlInicio = map (0 :) -- Equivale a: map (\xs -> 0 : xs)


{- Funciones de Orden Superior -}

-- map: aplica una función a cada elemento
duplicarLista :: [Int] -> [Int]
duplicarLista = map (*2)

-- filter: filtra los elementos que cumplen un predicado
soloPares :: [Int] -> [Int]
soloPares = filter even
-- soloPares [1, 2, 3, 4]  ==>  [2, 4]

-- composición de funciones (.): aplica primero 'length' y al resultado 'even'
longitudEsPar :: String -> Bool
longitudEsPar = even . length

-- plegado o reducción:
sumarTodo :: [Int] -> Int
sumarTodo = foldr (+) 0         -- Reemplaza cada ':' por (+) y el '[]' por 0


{- Polimorfismo Paramétrico -}

-- Funciona para listas de CUALQUIER tipo 'a' sin importar qué sea 'a'
longitud :: [a] -> Int
longitud []     = 0
longitud (_:xs) = 1 + longitud xs

invertirPar :: (a, b) -> (b, a)
invertirPar (x, y) = (y, x)

{- Polimorfismo Ad-Hoc (Typeclasses) -}

-- 1. Eq (Igualdad: habilita == y /=)
sonIguales :: Eq a => a -> a -> Bool
sonIguales x y = x == y

-- 2. Ord (Orden: habilita <, >, <=, >=)
mayor :: Ord a => a -> a -> a
mayor x y
    | x >= y    = x
    | otherwise = y

-- 3. Num (Números en general: habilita +, -, *)
cuadrado :: Num a => a -> a
cuadrado x = x * x