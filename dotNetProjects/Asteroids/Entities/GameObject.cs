using Asteroids.Core;
using System;
using System.Collections.Generic;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Media.Animation;
using System.Windows.Shapes;

namespace Asteroids.Entities
{
    abstract class GameObject
    {
        Vector position; //X and Y
        bool isAlive = true; //Is object alive or killed
        double speedX, speedY; //Speeds in both axis
        int rotation; //Rotation (0-360)



        public virtual void Update(double dt) 
        {
            this.position.X += this.speedX * dt;
            this.position.Y += this.speedY * dt;
        }

        public bool Collision(GameObject a, GameObject b) 
        {
            //TODO
            return false;
        }

    }
}
