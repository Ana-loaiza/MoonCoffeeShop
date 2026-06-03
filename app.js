document.addEventListener("DOMContentLoaded", () => {

    console.log("Moon Coffee Shop cargado correctamente");

    const botones = document.querySelectorAll(".btn-primary");

    botones.forEach(boton => {

        boton.addEventListener("mouseenter", () => {

            boton.style.transform = "scale(1.05)";

        });

        boton.addEventListener("mouseleave", () => {

            boton.style.transform = "scale(1)";

        });

    });

});