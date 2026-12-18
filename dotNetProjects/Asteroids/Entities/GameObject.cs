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
        public Vector position; //X and Y
        public bool isAlive = true; //Is object alive or killed
        public double speedX, speedY; //Speeds in both axis
        public double rotation; //Rotation (0-360)
        public double radius;

        public GameObject(Vector position, double radius) { 
            this.position = position;
            this.radius = radius;
        }


        public virtual void Update(double dt) 
        {
            this.position.X += this.speedX * dt;
            this.position.Y += this.speedY * dt;
        }

        public bool CollidesWith(GameObject a, GameObject b) 
        {
            //TODO
            return false;
        }
    }
}
