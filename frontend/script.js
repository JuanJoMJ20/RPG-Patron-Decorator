function startBattle() {
    // 1. Leer qué equipamiento seleccionó el jugador
    const hasArmor = document.getElementById('armorCheckbox').checked;
    const hasSword = document.getElementById('swordCheckbox').checked;
    const hasBuff = document.getElementById('buffCheckbox').checked;
    
    const battleLogElement = document.getElementById('battleLog');
    battleLogElement.textContent = "Simulando combate...";

    // 2. Construir la URL con los parámetros hacia nuestra API en Java
    const url = `/api/combat?armor=${hasArmor}&sword=${hasSword}&buff=${hasBuff}`;

    // 3. Hacer la petición GET al servidor HTTP nativo
    fetch(url)
        .then(response => {
            if (!response.ok) {
                throw new Error('Error en la comunicación con el servidor');
            }
            return response.text();
        })
        .then(data => {
            // 4. Mostrar el reporte de batalla generado por el CombatSimulator de Java
            battleLogElement.textContent = data;
        })
        .catch(error => {
            console.error('Error:', error);
            battleLogElement.textContent = "Hubo un error al simular la batalla. Asegúrate de que el servidor Java esté corriendo desde el Main.java.";
        });
}